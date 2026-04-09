package com.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.Result;
import com.web.service.LogService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/log")
@Slf4j
public class LogController {
    
    @Autowired
    private LogService logService;
    
    /**
     * 日志信息分页查询
     * @param page 页码，默认1
     * @param pageSize 每页大小，默认10
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result getPage(Integer page, Integer pageSize) {
        // 设置默认值
        if (page == null || page < 1) {
            page = 1;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = 10;
        }
        
        log.info("日志分页查询：page={}, pageSize={}", page, pageSize);
        return Result.success(logService.getPage(page, pageSize));
    }
}