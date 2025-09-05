package com.abc.jxc.Dao;

import com.abc.jxc.entity.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserInterface {
    public int  add(User user);

    public int  edit(User user);

    public int delete(User user);

    public List<User> query(@Param("user") User user,
                            @Param("roleparm") RoleParm roleParm);

    public long queryCount(@Param("user") User user);

    public User selectUser(@Param("account") String account,
                           @Param("password") String password);

    public User selectById(String userId);

    public int updatePassword(@Param("userId") String userId,
                              @Param("password") String password);
}
