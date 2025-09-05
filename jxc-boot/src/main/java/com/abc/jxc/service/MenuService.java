package com.abc.jxc.service;

import com.abc.jxc.Dao.MenuInterface;
import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MenuService {
    @Resource
    MenuInterface menuInterface;


    public ResultUtils add(Menu menu) {
        menuInterface.add(menu);
        return ResultUtils.success("新增成功");
    }

    public void edit(Menu menu) {
        menuInterface.edit(menu);
    }

    public void delete(Menu menu) {
        menuInterface.delete(menu);
    }

    public List<Menu> listAllOrderByAsc() {
        return menuInterface.listAllOrderByAsc();
    }

    public List<Menu> getParent() {
        List<Menu> menuList = menuInterface.selectParentMenus();
        Menu menu = new Menu();
        menu.setText("顶级菜单");
        menu.setLabel("顶级菜单");
        menu.setPid(-1L);
        menu.setMenuId(0L);
        menu.setValue(0L);
        menuList.add(menu);
        List<Menu> tree = MakeMenuTree.makeTree(menuList, -1L);
        return tree;
    }

    public List<Menu> list(Long menuId) {
        return menuInterface.list(menuId);
    }

    public List<Menu> getMenuByUserId(String userId) {
        return menuInterface.getMenuByUserId(userId);
    }

    public List<Menu> getMenuByRoleId(Integer id) {
        return menuInterface.getMenuByRoleId(id);
    }

    public List<Menu> listAll() {
        return menuInterface.listAll();
    }

}
