package com.jimmy.demo_usermgmt.service;

import com.jimmy.demo_usermgmt.pojo.ResponseMessage;
import com.jimmy.demo_usermgmt.pojo.dto.UserDto;
import com.jimmy.demo_usermgmt.pojo.entity.User;

public interface IUserService {
    /**
     * 添加单个用户
     * @param userDto 需要添加的用户信息
     */
    User addUser(UserDto userDto);

    /**
     * 查询单个用户
     * @param userId  需要查询的用户id
     */
    User getUser(Integer userId);

    /**
     * 修改单个用户
     * @param userDto  需要修改的用户id和信息
     */
    User editUser(UserDto userDto);

    /**
     * 删除单个用户
     * @param userId  需要删除的用户id
     */
    void deleteUser(Integer userId);
}
