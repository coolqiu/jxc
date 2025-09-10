package com.abc.jxc.entity;

import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class MakeMenuTree {
    public static List<Menu> makeTree(List<Menu> menuList, Long pid){
        List<Menu> list = new ArrayList<>();
        if(menuList == null){
            return list;
        }
        
        // Remove duplicates based on menuId and add null safety
        Set<Long> processedIds = new HashSet<>();
        List<Menu> deduplicatedMenus = menuList.stream()
            .filter(item -> item != null && item.getMenuId() != null && item.getPid() != null)
            .filter(item -> processedIds.add(item.getMenuId())) // This will return false for duplicates
            .collect(Collectors.toList());
        
        for (Menu item : deduplicatedMenus) {
            try {
                if (item.getPid().equals(pid)) {
                    Menu menu = new Menu();
                    BeanUtils.copyProperties(item, menu);
                    
                    // Null safety for text field
                    if (item.getText() != null) {
                        menu.setLabel(item.getText());
                    }
                    menu.setValue(item.getMenuId());
                    
                    List<Menu> children = makeTree(deduplicatedMenus, item.getMenuId());
                    menu.setChildren(children);
                    list.add(menu);
                }
            } catch (Exception e) {
                // Log error but continue processing other menu items
                System.err.println("Error processing menu item with ID: " + item.getMenuId() + ", Error: " + e.getMessage());
            }
        }
        return list;
    }

    public static List<RouterVo> makeRouter(List<Menu> menuList, Long pid){
        List<RouterVo> list = new ArrayList<>();
        
        // Null safety and deduplication
        if (menuList == null) {
            return list;
        }
        
        // Remove duplicates and filter null values
        Set<Long> processedIds = new HashSet<>();
        Optional.ofNullable(menuList).orElse(new ArrayList<>())
                .stream()
                .filter(item -> item != null && item.getMenuId() != null && item.getPid() != null)
                .filter(item -> processedIds.add(item.getMenuId())) // Deduplication
                .filter(item -> item.getPid().equals(pid))
                .forEach(item -> {
                    try {
                        RouterVo router = new RouterVo();
                        
                        // Add null safety for all properties
                        router.setName(item.getName() != null ? item.getName() : "");
                        router.setPath(item.getPath() != null ? item.getPath() : "");
                        
                        List<RouterVo> children = makeRouter(menuList, item.getMenuId());
                        router.setChildren(children);
                        
                        if(item.getPid() == 0L){
                            router.setComponent("Layout");
                            if("1".equals(item.getType())){
                                router.setRedirect(item.getPath());
                                List<RouterVo> listChild = new ArrayList<>();
                                RouterVo child = new RouterVo();
                                child.setName(item.getName() != null ? item.getName() : "");
                                child.setPath(item.getPath() != null ? item.getPath() : "");
                                child.setComponent(item.getUrl() != null ? item.getUrl() : "");
                                
                                // Null safety for code splitting
                                String[] roles = (item.getCode() != null) ? item.getCode().split(",") : new String[]{};
                                child.setMeta(child.new Meta(
                                        item.getText() != null ? item.getText() : "",
                                        item.getIcon() != null ? item.getIcon() : "",
                                        roles
                                ));
                                listChild.add(child);
                                router.setChildren(listChild);
                                router.setPath((item.getPath() != null ? item.getPath() : "") + "parent");
                                router.setName((item.getName() != null ? item.getName() : "") + "parent");
                            }
                        } else {
                            router.setComponent(item.getUrl() != null ? item.getUrl() : "");
                        }
                        
                        // Null safety for meta information
                        String[] roles = (item.getCode() != null) ? item.getCode().split(",") : new String[]{};
                        router.setMeta(router.new Meta(
                                item.getText() != null ? item.getText() : "",
                                item.getIcon() != null ? item.getIcon() : "",
                                roles
                        ));
                        list.add(router);
                    } catch (Exception e) {
                        // Log error but continue processing other menu items
                        System.err.println("Error processing router for menu ID: " + item.getMenuId() + ", Error: " + e.getMessage());
                    }
                });
        return list;
    }
}
