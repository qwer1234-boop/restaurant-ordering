package com.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 修改老板密码请求。
 * 必须提供旧密码，防止拿到 token 后直接改密码。
 */
@Data
public class OwnerChangePasswordDTO {

    @NotBlank(message = "请输入旧密码")
    private String oldPassword;

    @NotBlank(message = "请输入新密码")
    @Size(min = 6, max = 32, message = "新密码长度必须是 6-32 位")
    private String newPassword;
}
