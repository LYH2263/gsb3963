package com.example.contact.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.contact.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
