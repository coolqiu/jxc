package com.abc.jxc.service;

import com.abc.jxc.Dao.RoleInterface;
import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.Role;
import com.abc.jxc.entity.RoleParm;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class RoleService {

    @Resource
    RoleInterface roleInterface;

    public ResultUtils add(Role role) {
        roleInterface.add(role);
        return ResultUtils.success("新增成功");
    }

    public void edit(Role role){
        roleInterface.edit(role);
    }

    public void delete(Role role){
        roleInterface.delete(role);
    }

    public ResultUtils query(Role role, RoleParm roleParm) {
        Map map = new HashMap<>();
        int start =(roleParm.getCurrentPage()-1)*roleParm.getPageSize();
        roleParm.setStart(start);
        List<Role> query = roleInterface.query(role,roleParm);
        map.put("rows",query);
        long l = roleInterface.queryCount(role);
        map.put("total",l);
        return ResultUtils.success(map);
    }

    public List<Role> list() {
        return roleInterface.list();
    }
}
