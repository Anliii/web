package com.web.service.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.web.mapper.ClazzMapper;
import com.web.pojo.Clazz;
import com.web.pojo.ClazzQueryParam;
import com.web.pojo.PageResult;
import com.web.service.ClazzService;

import org.springframework.stereotype.Service;

@Service
public class ClazzServiceImlp implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Override
    public PageResult<Clazz> getPage(ClazzQueryParam clazzQueryParam) {
        Page<Clazz> page = PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize())
                                .doSelectPage(() -> clazzMapper.list(clazzQueryParam));
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    public void save(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        Clazz clazz = clazzMapper.selectByPrimaryKey(id);
        clazz.setUpdateTime(LocalDateTime.now());
        return clazz;
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateByPrimaryKeySelective(clazz);
    }

    @Override
    public List<Clazz> list() {
        return clazzMapper.listAll();
    }
}
