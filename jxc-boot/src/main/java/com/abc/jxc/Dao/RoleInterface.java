package com.abc.jxc.Dao;

import com.abc.jxc.entity.Role;
import com.abc.jxc.entity.RoleParm;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleInterface {
    public void add(Role role);

    public void edit(Role role);

    public void delete(Role role);

    public List<Role> query(@Param("role") Role role,
                            @Param("roleparm") RoleParm roleParm);

    public long queryCount(@Param("role") Role role);

    public  List<Role> list();
}
