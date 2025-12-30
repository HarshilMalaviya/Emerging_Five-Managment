package com.emerging_five.managment.utility;

import lombok.Data;

@Data
public class PasswordUtility {
    private String  oldPassword;
    private String newPassword;
    private String confirmPassword;
}
