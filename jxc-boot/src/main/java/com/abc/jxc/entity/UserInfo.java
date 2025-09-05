package com.abc.jxc.entity;

import lombok.Data;

@Data
public class UserInfo {
    private String userId;
    private String name;
    private Object[] permissions;
}
