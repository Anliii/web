package com.web.controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.pojo.PageResult;
import com.web.pojo.Result;
import com.web.pojo.Stu;
import com.web.pojo.StuQueryParam;
import com.web.service.StuService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RequestMapping("/students")
@RestController
@Slf4j
public class StuController {
    @Autowired
    private StuService stuService;

    @GetMapping
    public Result get(StuQueryParam param) {
        log.info("param: {}", param);
        PageResult<Stu> pageResult = stuService.list(param);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        log.info("ids: {}", ids);
        List<Integer> idList = Arrays.stream(ids.split(","))
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toList());
        stuService.delete(idList);
        return Result.success();
    }   

    @PostMapping
    public Result insert(@RequestBody Stu stu) {
        log.info("stu: {}", stu);
        stuService.insert(stu);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id获取学生信息：{}", id);
        Stu stu = stuService.getById(id);
        return Result.success(stu);
    }
    
    @PutMapping
    public Result update(@RequestBody Stu stu) {
        log.info("stu: {}", stu);
        stuService.update(stu);
        return Result.success();
    }
    
    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("更新学生违规分数：id={}, score={}", id, score);
        stuService.updateViolation(id, score);
        return Result.success();
    }
    
}
