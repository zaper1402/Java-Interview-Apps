package org.ashir.basicinterviewfeatures.user.controller;


import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.ashir.basicinterviewfeatures.exceptions.BaseException;
import org.ashir.basicinterviewfeatures.user.dto.UserCreateDto;
import org.ashir.basicinterviewfeatures.user.dto.UsersRespDto;
import org.ashir.basicinterviewfeatures.user.services.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("")
    public ResponseEntity<Object> getAllUsers(@RequestParam(required = true) String name,
                                              @RequestParam(required = true) int page,
                                              @RequestParam(required = false, defaultValue = "5") int size) {
        try {
            Page<UsersRespDto> resp = userService.getAllUsers(name,page,size);

            return  ResponseEntity.ok(resp);
        }catch(Exception e) {
           throw e;
        }

    }

    @PostMapping("/bulk")
    public ResponseEntity<List<UsersRespDto>> createBulkUsers(@RequestBody List<UserCreateDto> users) {
        try {
            List<UsersRespDto> createdUsers = userService.createBulkUsers(users);
            return ResponseEntity.ok(createdUsers);
        } catch (Exception e) {
            throw  e;
        }

    }
}
