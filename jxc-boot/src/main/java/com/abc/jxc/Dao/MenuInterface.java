package com.abc.jxc.Dao;

import com.abc.jxc.entity.AssignTreeParm;
import com.abc.jxc.entity.AssignTreeVo;
import com.abc.jxc.entity.Menu;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuInterface {
    public void add(Menu menu);

    public void edit(Menu menu);

    public void delete(Menu menu);

    public List<Menu> listAllOrderByAsc();

    public List<Menu> selectParentMenus();

    public List<Menu> list(@Param("menuId") Long menuId);

    public List<Menu> getMenuByUserId(@Param("userId") String userId);

    public List<Menu> getMenuByRoleId(@Param("id") Integer id);

    public List<Menu> listAll();



}
