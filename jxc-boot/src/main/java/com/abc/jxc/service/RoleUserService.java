package com.abc.jxc.service;

import com.abc.jxc.Dao.RoleUserInterface;
import com.abc.jxc.entity.RoleUser;
import com.abc.jxc.entity.User;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RoleUserService {
    @Resource
    RoleUserInterface roleUserInterface;

    public void saveBatch(RoleUser roles) {
        roleUserInterface.saveBatch(roles);
    }

    public List<RoleUser> getRoleIds(User user) {
        return roleUserInterface.getRoleIds(user);
    }

    public void remove(User user) {
        roleUserInterface.remove(user);
    }
}
