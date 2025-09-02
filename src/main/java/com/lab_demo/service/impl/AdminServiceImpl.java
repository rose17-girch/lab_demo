package com.lab_demo.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lab_demo.bean.*;
import com.lab_demo.common.Result;
import com.lab_demo.mapper.AdminMapper;
import com.lab_demo.mapper.InterviewResultMapper;
import com.lab_demo.mapper.InterviewStudentMapper;
import com.lab_demo.mapper.StudentMapper;
import com.lab_demo.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private InterviewStudentMapper interviewStudentMapper;
    @Autowired
    private InterviewResultMapper interviewResultMapper;
    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Result<Admin> login(String username, String password) {
        Admin admin = baseMapper.selectOne(new LambdaQueryWrapper<Admin>()
                .eq(Admin::getUsername, username)
                .eq(Admin::getPassword, password));
        if (admin == null) {
            return Result.fail("用户名或密码错误");
        }
        return Result.success(admin);
    }

//    @Override
//    public Result<?> listRegisterStudents(Integer pageNum, Integer pageSize) {
//        Page<Student> page = new Page<>(pageNum, pageSize);
//        Page<Student> studentPage = studentMapper.selectPage(page, null);
//        return Result.success(studentPage);
//    }
//
//    @Override
//    public Result<?> listInterviewStudents(Integer pageNum, Integer pageSize) {
//        Page<InterviewStudent> page = new Page<>(pageNum, pageSize);
//        Page<InterviewStudent> studentPage = interviewStudentMapper.selectPage(page, null);
//        return Result.success(studentPage);
//    }
//
//    @Override
//    public Result<?> listInterviewResults(Integer pageNum, Integer pageSize) {
//        Page<InterviewResult> page = new Page<>(pageNum, pageSize);
//        Page<InterviewResult> resultPage = interviewResultMapper.selectPage(page, null);
//        return Result.success(resultPage);
//    }


    @Override
    public PageInfo<Student> listRegisterStudents(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Student> list = studentMapper.selectList(null);
        return new PageInfo<>(list);
    }

    // 分页查询报名学生（PageHelper）
    @Override
    public PageInfo<InterviewStudent> listInterviewStudents(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<InterviewStudent> list = interviewStudentMapper.selectList(null);
        return new PageInfo<>(list);

    }

    // 分页查询面试结果（PageHelper）
    @Override
    public PageInfo<InterviewResult> listInterviewResults(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<InterviewResult> results = adminMapper.selectInterviewResults();
        return new PageInfo<>(results);

    }

    @Override
    public Result<?> updateStudent(Student student) {
        studentMapper.updateById(student);
        return Result.success(null);
    }

    @Override
    public Result<?> addApplyStudent(InterviewStudent interviewStudent) {
       interviewStudentMapper.insert(interviewStudent);

        return Result.success(interviewStudent);
    }

    @Override
    public Result<?> deleteApplyStudent(String studentId) {
        interviewStudentMapper.delete(new LambdaQueryWrapper<InterviewStudent>()
                .eq(InterviewStudent::getStudentId, studentId));
        return Result.success(null);
    }


}

