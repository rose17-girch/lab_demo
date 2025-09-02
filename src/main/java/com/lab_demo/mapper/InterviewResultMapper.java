package com.lab_demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab_demo.bean.InterviewResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface InterviewResultMapper extends BaseMapper<InterviewResult> {
    // 可扩展自定义 SQL
     @Select("SELECT * FROM interview_result WHERE student_name = #{studentName}")
        InterviewResult queryInterviewResult(String studentName);
}
