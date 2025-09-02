package com.lab_demo.controller;

import com.lab_demo.bean.*;
import com.lab_demo.common.Result;
import com.lab_demo.service.StudentService;

import io.micrometer.common.lang.NonNullApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
@Tag(name="学生页面操作")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    @Operation(summary="学生注册")
    public Result<?> register(@RequestBody Student student) {
        System.out.println(student);
        return studentService.register(student);

    }

    @PostMapping("/login")
    @Operation(summary="学生登录")
    public Result<?> login(@RequestParam String studentId, @RequestParam String password) {
        return studentService.login(studentId, password);
    }
    @Operation(summary="学生报名")
    @PostMapping("/apply")

    public Result<?> apply(@RequestBody InterviewStudent interviewStudent) {
        return studentService.applyInterview(interviewStudent);
    }

    @GetMapping("/interview/result")
    @Operation(summary="查看面试结果")
    public Result<?> getInterviewResult(@RequestParam String student_name) {
        return studentService.getInterviewResult(student_name);
    }

    @GetMapping("/direction/data")
    @Operation(summary="查看四大方向数据")
    public Result<?> getDirectionData() {
        return studentService.getDirectionData();
    }

    @GetMapping("/study/path")
    @Operation(summary="查看学习路线")
    public Result<?> getStudyPath() {
        return studentService.getStudyPath();
    }
}
