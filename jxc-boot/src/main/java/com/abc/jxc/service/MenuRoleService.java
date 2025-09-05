package com.abc.jxc.service;

import com.abc.jxc.Dao.MenuRoleInterface;
import com.abc.jxc.entity.SaveMenuParm;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;


@Service
public class MenuRoleService {

    @Resource
    MenuRoleInterface menuRoleInterface;

    public void saveMenuRole(SaveMenuParm parm) {
        menuRoleInterface.delete(parm.getId());
        menuRoleInterface.saveMenuRole(parm.getId(),parm.getList());
    }
}
