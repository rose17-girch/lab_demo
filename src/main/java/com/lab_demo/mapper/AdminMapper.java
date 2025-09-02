package com.lab_demo.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab_demo.bean.Admin;
import com.lab_demo.bean.InterviewResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


//@Mapper
//public interface AdminMapper {
//
//    public Admin findAdminById(Integer id);
//
//    Admin selectOne(LambdaQueryWrapper<Admin> eq);
//}

@Mapper
public interface AdminMapper extends BaseMapper<Admin> {
    Admin findAdminById(int i);
    // 自定义 SQL 可在此扩展
    @Select("SELECT r.* FROM interview_result r LEFT JOIN student s ON r.student_id = s.student_id")
    List<InterviewResult> selectInterviewResults();
}
