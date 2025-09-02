package com.lab_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab_demo.bean.InterviewResult;
import com.lab_demo.bean.InterviewStudent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper
public interface InterviewStudentMapper extends BaseMapper<InterviewStudent> {


        // 注解方式示例（简单场景），也可在 XML 里配 <select>

}
    // 可扩展自定义 SQL

