package com.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 老板注册请求。
 * 用户名用于登录，密码只以 BCrypt 哈希保存。
 */
@Data
public class OwnerRegisterDTO {

    @NotBlank(message = "请输入用户名")
    @Pattern(regexp = "[A-Za-z0-9_]{3,32}",
            message = "用户名只能是 3-32 位字母、数字或下划线")
    private String username;

    @NotBlank(message = "请输入密码")
    @Size(min = 6, max = 32, message = "密码长度必须是 6-32 位")
    private String password;
}
