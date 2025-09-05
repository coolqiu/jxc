package com.abc.jxc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class LoginVo {
    private String userId;
    private String name;
    private String token;
    private UserInfo userInfo;
}
