package com.abc.jxc.Dao;

import com.abc.jxc.entity.RoleUser;
import com.abc.jxc.entity.User;

import java.util.List;

public interface RoleUserInterface {
    public int saveBatch( RoleUser roleUser);

    public List<RoleUser> getRoleIds(User user);

    public void remove(User user);
}
