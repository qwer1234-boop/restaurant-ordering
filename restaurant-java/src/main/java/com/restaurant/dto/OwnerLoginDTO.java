package com.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 老板端登录请求。
 * 账号来自 owner_account 表，密码用 BCrypt 校验，登录成功后返回短期 token。
 */
@Data
public class OwnerLoginDTO {

    /** 老板用户名，例如 admin。 */
    @NotBlank(message = "请输入用户名")
    private String username;

    /** 老板密码；初始管理员 admin 的默认密码是 8888。 */
    @NotBlank(message = "请输入老板密码")
    private String password;
}
