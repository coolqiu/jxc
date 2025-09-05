package com.abc.jxc.entity;

import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MakeMenuTree {
    public static List<Menu> makeTree(List<Menu> menuList,Long pid){
        List<Menu> list = new ArrayList<>();
        if(menuList == null){
            menuList = new ArrayList<>();
        }
        for (int i = 0; i < menuList.size(); i++) {
            Menu item = menuList.get(i);
            if(item != null && item.getPid() !=null && item.getPid().equals(pid)){
                Menu menu = new Menu();
                BeanUtils.copyProperties(item,menu);
                menu.setLabel(item.getText());
                menu.setValue(item.getMenuId());
                List<Menu> children = makeTree(menuList, item.getMenuId());
                menu.setChildren(children);
                list.add(menu);
            }
        }
        return list;
    }

    public static List<RouterVo> makeRouter(List<Menu> menuList,Long pid){
        List<RouterVo> list = new ArrayList<>();
        Optional.ofNullable(menuList).orElse(new ArrayList<>())
                .stream()
                .filter(item -> item != null && item.getPid().equals(pid))
                .forEach(item -> {
                    RouterVo router = new RouterVo();
                    router.setName(item.getName());
                    router.setPath(item.getPath());
                    List<RouterVo> children = makeRouter(menuList,item.getMenuId());
                    router.setChildren(children);
                    if(item.getPid() == 0L){
                        router.setComponent("Layout");
                        if(item.getType().equals("1")){
                            router.setRedirect(item.getPath());
                            List<RouterVo> listChild = new ArrayList<>();
                            RouterVo child = new RouterVo();
                            child.setName(item.getName());
                            child.setPath(item.getPath());
                            child.setComponent(item.getUrl());
                            child.setMeta(child.new Meta(
                                    item.getText(),
                                    item.getIcon(),
                                    item.getCode().split(",")
                            ));
                            listChild.add(child);
                            router.setChildren(listChild);
                            router.setPath(item.getPath() + "parent");
                            router.setName(item.getName() + "parent");
                        }
                    } else {
                        router.setComponent(item.getUrl());
                    }
                    router.setMeta(router.new Meta(
                            item.getText(),
                            item.getIcon(),
                            item.getCode().split(",")
                    ));
                    list.add(router);
                });
        return list;
    }
}
