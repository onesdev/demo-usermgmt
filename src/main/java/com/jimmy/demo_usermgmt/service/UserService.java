package com.jimmy.demo_usermgmt.service;

import com.jimmy.demo_usermgmt.pojo.ResponseMessage;
import com.jimmy.demo_usermgmt.pojo.dto.UserDto;
import com.jimmy.demo_usermgmt.pojo.entity.User;
import com.jimmy.demo_usermgmt.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service  // 注册成Spring的bean
public class UserService implements IUserService {
    @Autowired
    UserRepository userRepository;

    @Override
    public User addUser(UserDto userDto) {
        User userEntity = new User();
        // 将DTO对象转换成实体对象
        BeanUtils.copyProperties(userDto, userEntity);
        // 调用数据访问类，完成数据保存
        return userRepository.save(userEntity);
    }

    @Override
    public User getUser(Integer userId) {
        return userRepository.findById(userId).orElseThrow(() -> {
            throw new IllegalArgumentException("用户不存在，参数异常");
        });
    }

    @Override
    public User editUser(UserDto userDto) {
        User userEntity = new User();
        // 将DTO对象转换成实体对象
        BeanUtils.copyProperties(userDto, userEntity);
        // 调用数据访问类，完成数据保存
        return userRepository.save(userEntity);
    }

    @Override
    public void deleteUser(Integer userId) {
        userRepository.deleteById(userId);
    }
}
