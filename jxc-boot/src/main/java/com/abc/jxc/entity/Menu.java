package com.abc.jxc.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Menu {
    public String getType() {
        return this.type;
    }
    private Long menuId;
    private Long pid;
    private String code;
    private String text;
    private String icon;
    private String url;
    private String type;
    private String name;
    private String path;
    private Integer order;
    private String flag;
    private List<Menu> children = new ArrayList<>();
    private Long value;
    private String label;
}
