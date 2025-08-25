package com.example.milet.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper // MyBatis 매퍼임을 나타내는 어노테이션
public interface UserMapper {
	List selectUser(); // 모든 유저를 조회하는 메소드

}	