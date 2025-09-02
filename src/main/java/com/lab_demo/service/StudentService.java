package com.lab_demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lab_demo.bean.InterviewStudent;
import com.lab_demo.bean.Student;
import com.lab_demo.common.Result;


public interface StudentService extends IService<Student> {
    Result<?> register(Student student); // 学生注册

    Result<?> login(String studentId, String password); // 学生登录

    Result<?> applyInterview(InterviewStudent interviewStudent); // 学生报名

    Result<?> getInterviewResult(String student_name); // 查看面试结果

    Result<?> getDirectionData(); // 查看四大方向数据

    Result<?> getStudyPath(); // 查看学习路线
}

