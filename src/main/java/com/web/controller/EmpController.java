package com.web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.Emp;
import com.web.pojo.EmpQueryParam;
import com.web.pojo.PageResult;
import com.web.pojo.Result;
import com.web.service.EmpService;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/emps")
@Slf4j
public class EmpController {
    @Autowired
    private EmpService empService;
    // @GetMapping
    // public Result get(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "5") Integer pageSize, String name, Integer gender, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
    //     log.info("根据一页{}条数据获取员工信息", pageSize);
    //     PageResult<Emp> pageResult = empService.getPage(page, pageSize, name, gender, begin, end);
    //     return Result.success(pageResult);
    // }
    @GetMapping
    public Result get(EmpQueryParam param) {
        log.info("根据一页{}条数据获取员工信息", param.getPageSize());
        PageResult<Emp> pageResult = empService.getPage(param);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result post(@RequestBody Emp emp) {
        log.info("添加员工信息", emp);
        empService.insert(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam("ids") List<Integer> ids) {
        log.info("根据id删除员工信息,{}",ids);
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id获取员工信息,{}",id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    // 修改员工
    @PutMapping
    public Result put(@RequestBody Emp emp) {
        log.info("修改员工信息,{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
