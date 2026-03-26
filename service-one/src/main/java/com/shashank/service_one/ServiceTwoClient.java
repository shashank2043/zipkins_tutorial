package com.shashank.service_one;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "SERVICE-TWO")
public interface ServiceTwoClient {
    @GetMapping("/test")
    public void testRequest();
}
