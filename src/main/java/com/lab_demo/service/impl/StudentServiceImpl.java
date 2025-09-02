package com.lab_demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab_demo.bean.*;
import com.lab_demo.common.Result;
import com.lab_demo.mapper.InterviewResultMapper;
import com.lab_demo.mapper.InterviewStudentMapper;
import com.lab_demo.mapper.StudentMapper;
import com.lab_demo.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Autowired
    private InterviewStudentMapper interviewStudentMapper;

    @Autowired
    private InterviewResultMapper interviewResultMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public Result<Student> register(Student student) {
        // 简单校验：密码长度、手机号格式
        if (student.getPassword().length() < 6 || !student.getPhone().matches("^1[3-9]\\d{9}$")) {
            return Result.fail("密码需≥6位，手机号格式错误");
        }
        // 校验学号是否已存在
        if (baseMapper.exists(new LambdaQueryWrapper<Student>().eq(Student::getStudentId, student.getStudentId()))) {
            return Result.fail("学号已注册");
        }
        // 插入数据库
        int row = studentMapper.insert(student);
        System.out.println(row);
        if (row > 0) {
            System.out.println("OK");
        }else {
            System.out.println("FAIL");
        }
        return Result.success(student);
    }

    @Override
    public Result<Student> login(String studentId, String password) {
        Student student = baseMapper.selectOne(new LambdaQueryWrapper<Student>()
                .eq(Student::getStudentId, studentId)
                .eq(Student::getPassword, password));
        if (student == null) {
            return Result.fail("学号或密码错误");
        }
        return Result.success(student);
    }

    @Override
    public Result<Student> applyInterview(InterviewStudent interviewStudent) {
        // 校验学生是否已注册
        Student student = baseMapper.selectOne(new LambdaQueryWrapper<Student>()
                .eq(Student::getStudentId, interviewStudent.getStudentId()));
        if (student == null) {
            return Result.fail("学生未注册，请先注册");
        }
        // 校验是否已报名
        if (interviewStudentMapper.exists(new LambdaQueryWrapper<InterviewStudent>()
                .eq(InterviewStudent::getStudentId, interviewStudent.getStudentId()))) {
            return Result.fail("已报名，请勿重复提交");
        }
        // 插入报名信息
        interviewStudentMapper.insert(interviewStudent);
        return Result.success(null);
    }

    @Override
    public Result<?> getInterviewResult(String student_name) {
//        InterviewResult result = new InterviewResult();
        InterviewResult result = interviewResultMapper.queryInterviewResult(student_name);
                if(result==null)
                {
                    System.out.print("未查询到面试结果");
                }; // 需关联实际查询，此处简化
        return Result.success(result);

    }

    @Override
    public Result<?> getDirectionData() {
        // 直接返回需求中写死的内容
        return Result.success("嵌入式开发简介：嵌入式开发主要是为特定硬件平台开发专用软件，通常用于微控制器、单片机、\n" +
                "IoT设备等。\n" +
                "后台开发简介：后台开发主要负责服务器端的逻辑处理、数据库管理和业务功能的实现，是整个系\n" +
                "统的“大脑”。\n" +
                "前端开发简介：前端开发主要关注用户界面的设计和实现，通过HTML、CSS、JavaScript等技术将\n" +
                "视觉设计转化为交互体验。\n" +
                "安卓开发简介：安卓开发专注于为Android操作系统平台创建移动应用，覆盖智能手机、平板等设备。");
    }

    @Override
    public Result<?> getStudyPath() {
        // 直接返回需求中写死的内容
        return Result.success("四大方向学习路线：\n" +
                "嵌入式（Embedded Systems）：\n" +
                "基础知识： 学习嵌入式系统的基本原理、硬件结构和编程语言（如C、C++）。\n" +
                "学习硬件： 掌握单片机、传感器、嵌入式系统的设计和开发。\n" +
                "RTOS学习： 熟悉实时操作系统（RTOS）的使用和应用。\n" +
                "项目实践： 参与嵌入式项目，如智能家居、物联网设备等，实践应用技能。\n" +
                "后台开发（Backend Development）：\n" +
                "编程语言： 学习后台开发常用的编程语言，如Java、Python、Node.js等。\n" +
                "数据库： 掌握数据库设计和管理，如MySQL、MongoDB等。\n" +
                "框架技术： 学习后台开发框架，如Spring、Django等。\n" +
                "微服务架构： 了解微服务架构和RESTful API设计。\n" +
                "安全和性能优化： 学习如何保障系统安全性和性能优化。\n" +
                "前端开发（Frontend Development）：\n" +
                "HTML/CSS/JavaScript： 掌握前端基础技术，构建网页布局和交互效果。\n" +
                "框架和库： 学习流行的前端框架和库，如React、Vue.js等。\n" +
                "响应式设计： 了解响应式网页设计和移动端适配。\n" +
                "版本控制： 掌握Git等版本控制工具的使用。\n" +
                "跨平台开发： 学习跨平台开发技术，如React Native、Flutter等。\n" +
                "安卓开发（Android Development）：\n" +
                "Java/Kotlin： 掌握Java或Kotlin编程语言。\n" +
                "Android SDK： 学习Android开发工具和框架。\n" +
                "布局和界面设计： 了解Android布局和用户界面设计。" +
                "数据存储： 学习Android数据存储技术，如SQLite、Room等。" +
                "发布和优化： 学习应用发布流程和性能优化技巧。 ");
    }
}
