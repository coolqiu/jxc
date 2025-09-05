package com.abc.jxc.entity;

import lombok.Data;

@Data
public class UpdatePassWordParm {
    private String userId;
    private String oldPassword;
    private String password;
}
