package com.example.milet.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.milet.service.LoginService;

@Controller
public class LoginController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LoginController.class);
	
	@Autowired
    private LoginService loginService;
	
	@PostMapping("/Login.do")
	public String Login(Model model, @RequestBody Map<String, Object> param) {
		LOGGER.debug("ㅇㅇㅋㅅ ㅇㅌ");

		loginService.insertUser(param);
	    
		return "forward:/index.html";
	}
    
}