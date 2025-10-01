package com.jimmy.demo_usermgmt.repository;

import org.springframework.data.repository.CrudRepository;
import com.jimmy.demo_usermgmt.pojo.entity.User;
import org.springframework.stereotype.Repository;

@Repository // 注册成Spring的bean
public interface UserRepository extends CrudRepository <User, Integer>{  // 继承CrudRepository获得对User类的增删改查方法，这里要指定User类和主键类型
}
