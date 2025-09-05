package com.abc.jxc.service;

import com.abc.jxc.Dao.UserInterface;
import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.*;

import org.springframework.util.StringUtils;
import org.springframework.stereotype.Service;


import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Resource
    UserInterface userInterface;
    @Resource
    RoleUserService roleUserService;
    @Resource
    MenuService menuService;

    public void saveUser(User user) {
        user.setUserId(UUID.randomUUID().toString().replace("-",""));
        int i = userInterface.add(user);
        if(i>0){
            String[] split = user.getId().split(",");
            if(split.length>0){
                List<RoleUser> roles = new ArrayList<>();
                for (int j = 0; j < split.length; j++) {
                    RoleUser roleUser = new RoleUser();
                    roleUser.setUserId(user.getUserId());
                    roleUser.setId(Integer.valueOf(split[j]));
                    roles.add(roleUser);
                    roleUserService.saveBatch(roleUser);
                }
            }
        }
    }

    public void editUser(User user) {
        int i = userInterface.edit(user);
        if(i>0){
            String[] split = user.getId().split(",");
            roleUserService.remove(user);
            if(split.length>0){
                List<RoleUser> roles = new ArrayList<>();
                for (int j = 0; j < split.length; j++) {
                    RoleUser roleUser = new RoleUser();
                    roleUser.setUserId(user.getUserId());
                    roleUser.setId(Integer.valueOf(split[j]));
                    roles.add(roleUser);
                    roleUserService.saveBatch(roleUser);
                }
            }
        }
    }

    public void deleteUser(User user) {
        int i = userInterface.delete(user);
        if(i>0){
            roleUserService.remove(user);
        }
    }

    public ResultUtils query(User user, RoleParm roleParm) {
        Map map = new HashMap<>();
        int start =(roleParm.getCurrentPage()-1)*roleParm.getPageSize();
        roleParm.setStart(start);
        List<User> query = userInterface.query(user,roleParm);
        map.put("rows",query);
        long l = userInterface.queryCount(user);
        map.put("total",l);
        return ResultUtils.success(map);
    }

    public User selectUser(String account, String password) {
        return userInterface.selectUser(account,password);
    }

    public User selectById(String userId) {
        return userInterface.selectById(userId);
    }

    public AssignTreeVo getAssignTree(AssignTreeParm parm) {
        User user = userInterface.selectById(parm.getUserId());
        List<Menu> menuList = null;
        if(StringUtils.hasLength(user.getIsAdmin()) && "1".equals(user.getIsAdmin())){
            menuList = menuService.listAll();
        }else{
            menuList = menuService.getMenuByUserId(parm.getUserId());
        }
        List<Menu> makeTree = MakeMenuTree.makeTree(menuList,0L);
        List<Menu> roleList = menuService.getMenuByRoleId(parm.getId());
        List<Long> ids = new ArrayList<>();
        if (roleList != null) {
            for (Menu item : roleList) {
                if (item != null) {
                    ids.add(item.getMenuId());
                }
            }
        }
        AssignTreeVo vo = new AssignTreeVo();
        vo.setCheckList(ids.toArray());
        vo.setMenuList(makeTree);
        return vo;
    }

    public int updatePassword(String userId, String password) {
        return userInterface.updatePassword(userId,password);
    }

    public UserInfo getInfo(String userId) {
        User user = userInterface.selectById(userId);
        List<Menu> menuList = null;
        if(StringUtils.hasLength(user.getIsAdmin()) && "1".equals(user.getIsAdmin())){
            menuList = menuService.listAll();
        }else{
            menuList = menuService.getMenuByUserId(userId);
        }
        List<String> collect = new ArrayList<>();
        if (menuList != null) {
            for (Menu item : menuList) {
                if (item != null && StringUtils.hasLength(item.getCode())) {
                    collect.add(item.getCode());
                }
            }
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setName(user.getName());
        userInfo.setUserId(user.getUserId());
        userInfo.setPermissions(collect.toArray());
        return userInfo;
    }
}
