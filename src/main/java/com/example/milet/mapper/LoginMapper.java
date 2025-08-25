package com.example.milet.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper // MyBatis 매퍼임을 나타내는 어노테이션
public interface LoginMapper {
	int insertUser(Map param); // 모든 유저를 조회하는 메소드

}	