package com.lab_demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.lab_demo.bean.Admin;
import com.lab_demo.bean.InterviewResult;
import com.lab_demo.bean.InterviewStudent;
import com.lab_demo.bean.Student;
import com.lab_demo.common.Result;


public interface AdminService extends IService<Admin> {
    Result<?> login(String username, String password); // 管理员登录



    // 查看面试结果（分页）
    Result<?> updateStudent(Student student); // 修改学生信息
    Result<?> addApplyStudent(InterviewStudent interviewStudent); // 添加报名学生
    Result<?> deleteApplyStudent(String studentId); // 删除报名学生


    PageInfo<Student> listRegisterStudents(Integer pageNum, Integer pageSize);

    PageInfo<InterviewStudent> listInterviewStudents(Integer pageNum, Integer pageSize);

    PageInfo<InterviewResult> listInterviewResults(Integer pageNum, Integer pageSize);
}

