package com.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.Emp;
import com.web.pojo.LoginInfo;
import com.web.pojo.Result;
import com.web.service.EmpService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/login")
@Slf4j
public class LoginController {
    @Autowired
    private EmpService empService;

    @PostMapping
    public Result login(@RequestBody Emp emp) {
        log.info("emp: {}", emp);
        LoginInfo info = empService.login(emp);
        if (info == null) {
            return Result.error("登录失败");
        }
        return Result.success(info);
    }
}
