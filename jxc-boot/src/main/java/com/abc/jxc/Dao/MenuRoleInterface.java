package com.abc.jxc.Dao;

import com.abc.jxc.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MenuRoleInterface {

    boolean saveMenuRole(@Param("id") Integer id,
                         @Param("menuIds") List<Long> menuIds);


    void delete(Integer id);

}
