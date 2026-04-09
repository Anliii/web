package com.web.service.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.mapper.DeptMapper;
import com.web.pojo.Dept;
import com.web.service.DeptService;

@Service
public class DeptServiceLmpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> getAll() {
        return deptMapper.getAll();
    }
    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }
    @Override
    public void insert(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }
    @Override
    public Dept getById(Integer id) {
        // 需要修改dept的update_Time
        Dept dept = deptMapper.getById(id);
        dept.setUpdateTime(LocalDateTime.now());    
        return dept;
    }
    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
