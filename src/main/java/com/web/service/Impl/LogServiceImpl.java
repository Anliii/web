package com.web.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.mapper.LogMapper;
import com.web.pojo.OperateLog;
import com.web.pojo.PageResult;
import com.web.service.LogService;

@Service
public class LogServiceImpl implements LogService {
    
    @Autowired
    private LogMapper logMapper;
    
    @Override
    public PageResult<OperateLog> getPage(Integer page, Integer pageSize) {
        // 计算起始位置
        Integer start = (page - 1) * pageSize;
        // 查询总数
        Long total = logMapper.count();
        // 查询分页数据
        return new PageResult<>(total, logMapper.list(start, pageSize));
    }
    
    @Override
    public void insert(OperateLog log) {
        logMapper.insert(log);
    }
}