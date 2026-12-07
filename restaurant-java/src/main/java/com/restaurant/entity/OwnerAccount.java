package com.restaurant.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 老板账号（表 owner_account）。
 * 密码只保存 BCrypt 哈希，不保存明文。
 */
@Data
public class OwnerAccount {

    private Integer id;

    private String username;

    /** BCrypt 哈希，不是明文密码 */
    private String passwordHash;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
