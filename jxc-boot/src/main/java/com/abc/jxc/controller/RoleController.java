package com.abc.jxc.controller;

import com.abc.jxc.Dao.MenuRoleInterface;
import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.Role;

import com.abc.jxc.entity.RoleParm;
import com.abc.jxc.entity.SaveMenuParm;
import com.abc.jxc.entity.SelectItem;
import com.abc.jxc.service.MenuRoleService;
import com.abc.jxc.service.RoleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/role")
public class RoleController {
    @Resource
    RoleService roleService;

    @Resource
    MenuRoleService menuRoleService;

    @RequestMapping ("/add")
    public ResultUtils add(@RequestBody Role role){
        roleService.add(role);
        return ResultUtils.success("新增成功");
    }

    @RequestMapping("/edit")
    public ResultUtils edit(@RequestBody Role role){
        roleService.edit(role);
        return ResultUtils.success("编辑成功");
    }

    @RequestMapping("/delete")
    public ResultUtils delete(@RequestBody Role role){
        roleService.delete(role);
        return ResultUtils.success("删除成功");
    }

    @RequestMapping("/query")
    public ResultUtils query( Role role, RoleParm roleParm) {
        System.out.println(role);
        return roleService.query(role,roleParm);
    }

    @RequestMapping("/select")
    public ResultUtils select(){
        List<Role> list = roleService.list();
        List<SelectItem> selectItems = new ArrayList<>();
        if(list !=null){
            for(Role item : list){
                SelectItem vo = new SelectItem();
                vo.setCheck(false);
                vo.setLabel(item.getName());
                vo.setValue(item.getId());
                selectItems.add(vo);
            }
        }
        return ResultUtils.success(selectItems);
    }

    @RequestMapping("/saveMenuRole")
    public ResultUtils saveMenuRole(@RequestBody SaveMenuParm parm){
        menuRoleService.saveMenuRole(parm);
        return ResultUtils.success("分配成功");
    }
}
