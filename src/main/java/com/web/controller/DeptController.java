package com.web.controller;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.Dept;
import com.web.pojo.Result;
import com.web.service.DeptService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/depts")
public class DeptController {
    private final Logger logger = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
    @GetMapping
    public Result getAll(){
        logger.info("获取所有部门");
        List<Dept> deptList = deptService.getAll();
        return Result.success(deptList);
    }

    @DeleteMapping
    public Result delete(@Param("id") Integer id){
        logger.info("删除部门：{}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result postName(@RequestBody Dept dept) {
        logger.info("添加部门：{}", dept.getName());
        deptService.insert(dept);
        return Result.success();
    }
    
    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Integer id){
        logger.info("根据id获取部门：{}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result put(@RequestBody Dept dept){
        logger.info("更新部门");
        deptService.update(dept);
        return Result.success();
    }

}
