package com.example.milet.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.milet.service.UserService;

@Controller
public class UserController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(LoginController.class);
	
	@Autowired
    private UserService userService;
	
    @GetMapping("/test")
    public String list(Model model) {
    	
    	List<Map<String, Object>>  inc = userService.selectUser();
    	model.addAttribute("list", inc);
    	
    	return "test";
    }
    
    @GetMapping(value = {"/", "/{path:[^\\.]*}"})
    public String forwardToReactApp() {
    	LOGGER.debug("ㅇㅇㅋㅅ");
    	
        return "forward:/index.html";
    }
}