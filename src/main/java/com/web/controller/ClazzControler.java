package com.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.Clazz;
import com.web.pojo.ClazzQueryParam;
import com.web.pojo.PageResult;
import com.web.pojo.Result;
import com.web.service.ClazzService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzControler {
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result list(ClazzQueryParam clazzQueryParam) {
        log.info("list{}条信息", clazzQueryParam.getPageSize());
        PageResult<Clazz> pageResult = clazzService.getPage(clazzQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Integer id){
        log.info("删除班级：{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result post(@RequestBody Clazz clazz) {
        //TODO: process POST request
        log.info("新增班级：{}", clazz);
        clazzService.save(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id获取班级信息：{}", id);
        return Result.success(clazzService.getById(id));
    }
    
    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("更新班级：{}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("list")
    public Result getAll() {
        List<Clazz> clazzList = clazzService.list();
        return Result.success(clazzList);
    }
    
}
