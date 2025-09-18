package com.abc.jxc.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class User {
    public String getIsAdmin() {
        return this.isAdmin;
    }
    private String userId;
    private String account;
    private String name;
    private String password;
    private String email;
    private String isAdmin;
    private String remark;
    private String photo;
    private LocalDate birthday;
    private LocalDateTime createTime;
    private String id;
}
