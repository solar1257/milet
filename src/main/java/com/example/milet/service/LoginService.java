package com.example.milet.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.milet.mapper.LoginMapper;

@Service
public class LoginService {
	
	@Autowired
    private LoginMapper loginMapper;
	
    public void insertUser(Map param) {
        	
    	int inc = loginMapper.insertUser(param);  	
    	
    	return;
    }
}