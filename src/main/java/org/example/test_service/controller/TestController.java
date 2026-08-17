package org.example.test_service.controller;
import org.example.test_service.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private TestService testService;

    @GetMapping("get-data-from-service2")
    public ResponseEntity<?> getDataFromService2(){
       return testService.getDataFromService2();
    }
}
