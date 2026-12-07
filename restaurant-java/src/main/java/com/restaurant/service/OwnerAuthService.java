package com.restaurant.service;

import com.restaurant.common.BizException;
import com.restaurant.entity.OwnerAccount;
import com.restaurant.mapper.OwnerAccountMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 老板账号与登录会话。
 *
 * - 账号持久化在 owner_account 表，密码只存 BCrypt 哈希；
 * - 首次启动且表为空时，自动创建默认管理员 admin / 配置密码；
 * - token 仍是内存会话，重启后失效，适合课程演示。
 */
@Service
@RequiredArgsConstructor
public class OwnerAuthService {

    @Value("${app.owner.password:8888}")
    private String defaultOwnerPassword;

    @Value("${app.owner.token-hours:8}")
    private long tokenHours;

    private final OwnerAccountMapper ownerAccountMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /** token -> 登录用户 + 过期时间 */
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    private record Session(String username, Instant expiresAt) {
    }

    /**
     * 首次启动、账号表为空时创建默认管理员。
     * 密码来自 app.owner.password，默认 8888，数据库中只保存哈希。
     */
    @PostConstruct
    public void initDefaultAccount() {
        if (ownerAccountMapper.countAccounts() == 0) {
            OwnerAccount account = new OwnerAccount();
            account.setUsername("admin");
            account.setPasswordHash(passwordEncoder.encode(defaultOwnerPassword));
            ownerAccountMapper.insert(account);
        }
    }

    /**
     * 登录：按用户名查账号，BCrypt 校验密码，成功后签发 token。
     */
    public Map<String, Object> login(String username, String password) {
        String name = username == null ? "" : username.trim();
        OwnerAccount account = ownerAccountMapper.selectByUsername(name);

        if (account == null || password == null
                || !passwordEncoder.matches(password, account.getPasswordHash())) {
            throw new BizException("用户名或密码错误", 401);
        }

        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, new Session(account.getUsername(),
                Instant.now().plus(tokenHours, ChronoUnit.HOURS)));

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("token", token);
        data.put("username", account.getUsername());
        data.put("expiresIn", tokenHours * 3600);
        return data;
    }

    /**
     * 注册：用户名唯一，密码 BCrypt 哈希后入库。
     * 注册后不自动登录，前端跳回登录页。
     */
    @Transactional(rollbackFor = Exception.class)
    public void register(String username, String password) {
        String name = username == null ? "" : username.trim();
        if (ownerAccountMapper.selectByUsername(name) != null) {
            throw new BizException("用户名已存在", 409);
        }

        OwnerAccount account = new OwnerAccount();
        account.setUsername(name);
        account.setPasswordHash(passwordEncoder.encode(password));
        ownerAccountMapper.insert(account);
    }

    /**
     * 修改密码：先校验旧密码，再更新哈希。
     * token 仍然有效，但前端修改成功后会让用户重新登录。
     */
    @Transactional(rollbackFor = Exception.class)
    public void changePassword(String token, String oldPassword, String newPassword) {
        Session session = requireSession(token);
        OwnerAccount account = ownerAccountMapper.selectByUsername(session.username());

        if (account == null || !passwordEncoder.matches(oldPassword, account.getPasswordHash())) {
            throw new BizException("旧密码错误", 400);
        }

        ownerAccountMapper.updatePassword(account.getId(), passwordEncoder.encode(newPassword));
    }

    /**
     * 校验 token 是否存在且未过期；过期时顺手清理。
     */
    public boolean isValid(String token) {
        if (token == null || token.isBlank()) {
            return false;
        }
        Session session = sessions.get(token);
        if (session == null) {
            return false;
        }
        if (session.expiresAt().isBefore(Instant.now())) {
            sessions.remove(token);
            return false;
        }
        return true;
    }

    private Session requireSession(String token) {
        if (token == null || token.isBlank()) {
            throw new BizException("未登录或登录已过期", 401);
        }
        Session session = sessions.get(token);
        if (session == null || session.expiresAt().isBefore(Instant.now())) {
            sessions.remove(token);
            throw new BizException("未登录或登录已过期", 401);
        }
        return session;
    }
}
