package com.abc.jxc.controller;

import com.abc.jxc.common.utils.ResultUtils;
import com.abc.jxc.entity.*;
import com.abc.jxc.jwt.JwtUtils;
import com.abc.jxc.service.RoleUserService;
import com.abc.jxc.service.UserService;
import com.google.code.kaptcha.impl.DefaultKaptcha;
import org.apache.ibatis.annotations.Update;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sun.misc.BASE64Encoder;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;
    @Resource
    RoleUserService roleUserService;
    @Resource
    DefaultKaptcha defaultKaptcha;
    @Resource
    JwtUtils jwtUtils;


    @RequestMapping ("/add")
    public ResultUtils add(@RequestBody User user){
        userService.saveUser(user);
        return ResultUtils.success("新增成功");
    }

    @RequestMapping("/edit")
    public ResultUtils edit(@RequestBody User user){
        userService.editUser(user);
        return ResultUtils.success("编辑成功");
    }

    @RequestMapping("/delete")
    public ResultUtils delete(@RequestBody User user){
        userService.deleteUser(user);
        return ResultUtils.success("删除成功");
    }

    @RequestMapping("/query")
    public ResultUtils query( User user, RoleParm roleParm) {
        System.out.println(user);
        return userService.query(user,roleParm);
    }

    @RequestMapping("/getUserRoles")
    public ResultUtils getUserRoles(User user){
        List<RoleUser> list = roleUserService.getRoleIds(user);
        List<Integer> roleList = new ArrayList<>();
        Optional.ofNullable(list).orElse(new ArrayList<>())
                .forEach(item ->{
                    roleList.add(item.getId());
                });
        return ResultUtils.success(roleList);
    }

    @RequestMapping("/getImage")
    public ResultUtils imageCode(HttpServletRequest request){
        HttpSession session = request.getSession();
        String text = defaultKaptcha.createText();
        session.setAttribute("code",text);
        BufferedImage bufferedImage = defaultKaptcha.createImage(text);
        ByteArrayOutputStream outputStream = null;
        try{
            outputStream = new ByteArrayOutputStream();
            ImageIO.write(bufferedImage,"jpg",outputStream);
            BASE64Encoder encoder = new BASE64Encoder();
            String base64 = encoder.encode(outputStream.toByteArray());
            String captchaBase64 = "data:image/jpeg;base64," + base64.replaceAll("\r\n","");
            ResultUtils result = new ResultUtils();
            result.setCode(200);
            result.setMsg("生成成功");
            result.setData(captchaBase64);
            return result;
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
             try{
                 if(outputStream != null){
                     outputStream.close();
                 }
             } catch (IOException e) {
                 e.printStackTrace();
             }
        }
        return null;
    }

    @RequestMapping("/login")
    public ResultUtils login(HttpServletRequest request,@RequestBody LoginParm parm){
        String code = parm.getCode();
        HttpSession session = request.getSession();
        String code1 = (String) session.getAttribute("code");
        if(StringUtils.isEmpty(code1)){
            return ResultUtils.error(501,"验证码过期");
        }
        if(!code1.equals(code)){
            return ResultUtils.error(502,"验证码错误");
        }

        User user = userService.selectUser(parm.getAccount(),parm.getPassword());
        if(user == null){
            return ResultUtils.error(201,"用户名或密码不正确");
        }
        LoginVo vo = new LoginVo();
        vo.setUserId(user.getUserId());
        vo.setName(user.getName());
        Map<String,String> map = new HashMap<>();
        map.put("userId", user.getUserId());
        String token = jwtUtils.generateToken(map);
        UserInfo userInfo = userService.getInfo(user.getUserId());
        vo.setToken(token);
        vo.setUserInfo(userInfo);
        return ResultUtils.success(vo);
    }

    @RequestMapping("/getAssignTree")
    public ResultUtils getAssignTree(AssignTreeParm parm){
        AssignTreeVo assignTree = userService.getAssignTree(parm);
        return ResultUtils.success(assignTree);
    }

    @RequestMapping("/updatePassword")
    public ResultUtils updatePassword(@RequestBody UpdatePassWordParm parm){
        User user = userService.selectById(parm.getUserId());
        if(!parm.getOldPassword().equals(user.getPassword())){
            return ResultUtils.error(202,"原密码不正确");
        }
        int rows = userService.updatePassword(parm.getUserId(), parm.getPassword());
        if (rows > 0) {
            return ResultUtils.success("密码修改成功");
        } else {
            return ResultUtils.error(203, "密码修改失败");
        }
    }

    @RequestMapping("/getInfo")
    public ResultUtils getInfo(String userId) {
        UserInfo userInfo = userService.getInfo(userId);
        return ResultUtils.success(userInfo);
    }
}
