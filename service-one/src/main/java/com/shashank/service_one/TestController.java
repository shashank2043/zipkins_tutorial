package com.shashank.service_one;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final ServiceTwoClient client;

    public TestController(ServiceTwoClient client) {
        this.client = client;
    }

    @GetMapping("/test")
    public String testMapping(){
        client.testRequest();
        return "Request received";
    }
}
