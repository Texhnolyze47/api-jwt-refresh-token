package com.texhnolyze.auth_jwt_refresh_token_roles.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    
    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }
	
}
