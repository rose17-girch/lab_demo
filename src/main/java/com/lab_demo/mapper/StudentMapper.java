package com.lab_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab_demo.bean.Student;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // 可扩展自定义 SQL
}

