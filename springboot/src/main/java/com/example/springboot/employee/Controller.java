package com.example.springboot.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class Controller {

    @Autowired
    private UserService service;

    @PostMapping("/save")
    public ResponseEntity<UserEntity> saveUser(@RequestBody UserEntity userEntity) throws IllegalAccessException {
        return ResponseEntity.ok(service.saveUser(userEntity));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<UserEntity>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }
}
