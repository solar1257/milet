package com.example.milet.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.milet.mapper.UserMapper;

@Service
public class UserService {
	
	@Autowired
    private UserMapper userMapper;
	
    public List selectUser() {
        	
    	List<Map<String, Object>>  inc = userMapper.selectUser();  	

    	
    	String outputMessage = "";
    	List<String> ab = new ArrayList<String>();
    	List<String> lv = new ArrayList<String>();
    	String a = "LHJ";
    	String b = "JDH";
    	    	
    	ab.add(a);
    	ab.add(b);
    	
    	for(String aa : ab) {
    		outputMessage = aa.equals(a) ? "girl : " + aa : "man : " + aa;
    		lv.add(outputMessage);
    	}
    	
//    	lv.add("보고");
    	
    	int i=0;
    	String aa[] = {"l", "o", "v", "e"};
    	
    	while(i<aa.length) {
    		lv.add(aa[i]);
    		i++;
    	}
    	
    	String tt = "";
    	
    	for(String aaa : lv) {
    		tt += aaa;
    	}
    	
    	return inc;
    }
}