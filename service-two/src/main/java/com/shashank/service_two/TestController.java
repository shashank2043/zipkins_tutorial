package com.shashank.service_two;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/test")
    public void testRequest(){
        System.out.println("Request Received");
    }
}
