package com.jimmy.demo_usermgmt.controller;

import com.jimmy.demo_usermgmt.pojo.ResponseMessage;
import com.jimmy.demo_usermgmt.pojo.dto.UserDto;
import com.jimmy.demo_usermgmt.pojo.entity.User;
import com.jimmy.demo_usermgmt.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController  // 注册成Spring的bean，RESTful控制器组件，将方法返回值自动转化为JSON格式响应
@RequestMapping("/user")  // localhost:8080/user/**
public class UserController {

    @Autowired  // 自动装配依赖
    IUserService userService;

    // 使用RESTful风格
    // 增加用户
    @PostMapping  // URL:localhost:8080/user/, method:POST
    public ResponseMessage<User> add(@Validated @RequestBody UserDto userDto) {  // @Validated:开启参数验证；@RequestBody: 接收JSON文本，转成UserDto对象
        User userNew = userService.addUser(userDto);
        return ResponseMessage.success(userNew);
    }

    // 查询用户
    @GetMapping("/{userId}")  // URL:localhost:8080/user/1, method:GET
    public ResponseMessage<User> get(@PathVariable Integer userId) {
        User user = userService.getUser(userId);
        return ResponseMessage.success(user);
    }

    // 修改用户
    @PutMapping  // URL:localhost:8080/user/, method:PUT
    public ResponseMessage<User> edit(@Validated @RequestBody UserDto userDto) {  // @Validated:开启参数验证；@RequestBody: 接收JSON文本，转成UserDto对象
        User userNew = userService.editUser(userDto);
        return ResponseMessage.success(userNew);
    }

    // 删除用户
    @DeleteMapping("/{userId}")  // URL:localhost:8080/user/1, method:DELETE
    public ResponseMessage delete(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseMessage.success();
    }
}
