package com.web.service.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.web.mapper.StuMapper;
import com.web.pojo.PageResult;
import com.web.pojo.Stu;
import com.web.pojo.StuQueryParam;
import com.web.service.StuService;

@Service
public class StuServiceImpl implements StuService {
    @Autowired
    private StuMapper stuMapper;
    @Override
    public PageResult<Stu> list(StuQueryParam param) {
        Page<Stu> page = PageHelper.startPage(param.getPage(), param.getPageSize())
                            .doSelectPage(() -> stuMapper.list(param));
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public void delete(List<Integer> idList) {
        stuMapper.deleteBatch(idList);
    }

    @Override
    public void insert(Stu stu) {
        stu.setCreateTime(LocalDateTime.now());
        stu.setUpdateTime(LocalDateTime.now());
        stuMapper.insert(stu);
    }

    @Override
    public Stu getById(Integer id) {
        // 需要修改stu的update_Time
        Stu stu = stuMapper.getById(id);
        return stu;
    }

    @Override
    public void update(Stu stu) {
        stu.setUpdateTime(LocalDateTime.now());
        stuMapper.update(stu);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        Stu stu = stuMapper.getById(id);
        if (stu != null) {
            stu.setViolationCount(stu.getViolationCount() + 1);
            stu.setViolationScore(stu.getViolationScore() + score);
            stu.setUpdateTime(LocalDateTime.now());
            stuMapper.update(stu);
        }
    }
   }
