package com.web.service.Impl;



import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.web.mapper.EmpExprMapper;
import com.web.mapper.EmpMapper;
import com.web.pojo.Emp;
import com.web.pojo.EmpExpr;
import com.web.pojo.EmpQueryParam;
import com.web.pojo.LoginInfo;
import com.web.pojo.PageResult;
import com.web.service.EmpService;
import com.web.utils.JwtUtils;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    // @Override
    // public PageResult<Emp> getPage(Integer page, Integer pageSize) {
    //     Integer start = (page - 1) * pageSize;
    //     Long total = empMapper.count();
    //     List<Emp> pageRows = empMapper.list(start, pageSize);
    //     return new PageResult<Emp>(total, pageRows);
    // }
    @Override
    public PageResult<Emp> getPage(EmpQueryParam param) {
        Page<Emp> p = PageHelper.startPage(param.getPage(), param.getPageSize())
                                .doSelectPage(() -> empMapper.list(param));
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insert(Emp emp) {
        // 1. 保存员工基本信息
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

        // 2. 保存员工工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(expr -> {
                expr.setEmpId(emp.getId());
            });
            empExprMapper.insert(exprList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.selectByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        // 1. 更新员工基本信息 
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        
        // 2. 更新员工工作经历信息
        // 2.1 先删除员工工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        
        // 2.2 再保存员工工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(expr -> {
                expr.setEmpId(emp.getId());
            });
            empExprMapper.insert(exprList);
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        //如果不存在员工，返回null
        if (e != null) {
            // 生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String token = JwtUtils.generateToken(claims);
            // 3. 返回登录成功信息
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
        }
        return null;
    } 
}
