package com.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.web.pojo.EmpExpr;

@Mapper
public interface EmpExprMapper {
    public void insert(List<EmpExpr> exprList);

    public void deleteByEmpIds(List<Integer> ids);
    
} 
