package com.abc.jxc.controller;

import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.*;
import com.abc.jxc.service.MenuService;
import com.abc.jxc.service.UserService;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {
    @Resource
    MenuService menuService;
    @Resource
    UserService userService;

    @RequestMapping ("/add")
    public ResultUtils add(@RequestBody Menu menu){
        menuService.add(menu);
        return ResultUtils.success("新增成功");
    }

    @RequestMapping("/edit")
    public ResultUtils edit(@RequestBody Menu menu){
        menuService.edit(menu);
        return ResultUtils.success("编辑成功");
    }

    @RequestMapping("/delete")
    public ResultUtils delete(@RequestBody Menu menu){
        List<Menu> list = menuService.list(menu.getMenuId());
        if(list != null && list.size() > 0){
            return ResultUtils.error(500,"该菜单存在下级,不能删除");
        }
        menuService.delete(menu);
        return ResultUtils.success("删除成功");
    }

    @RequestMapping("/list")
    public ResultUtils list() {
        List<Menu> list = menuService.listAllOrderByAsc();
        List<Menu> menuList = MakeMenuTree.makeTree(list,0L);
        return ResultUtils.success(menuList);
    }

    @RequestMapping("/getParent")
    public ResultUtils getParent(){
        List<Menu> list = menuService.getParent();
        return ResultUtils.success(list);
    }

    @RequestMapping("/getMenuList")
    public ResultUtils getMenuList(@org.springframework.web.bind.annotation.RequestParam("userId") String userId){
        User user = userService.selectById(userId);
        if(user == null){
            return ResultUtils.error(500, "用户不存在，userId=" + userId);
        }
        List<Menu> menuList = null;
        if(StringUtils.hasLength(user.isAdmin) && "1".equals(user.isAdmin)){
            menuList = menuService.listAll();
        }else{
            menuList = menuService.getMenuByUserId(userId);
        }
        List<Menu> collect = new ArrayList<>();
        if (menuList != null) {
            for (Menu item : menuList) {
                if (item != null && StringUtils.hasLength(item.type) && !"2".equals(item.type)) {
                    collect.add(item);
                }
            }
        }
        List<RouterVo> router = MakeMenuTree.makeRouter(collect, 0L);
        return ResultUtils.success(router);
    }
}
