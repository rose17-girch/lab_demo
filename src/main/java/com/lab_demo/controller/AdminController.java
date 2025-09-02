//package com.lab_demo.controller;
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.lab_demo.bean.Admin;
//import com.lab_demo.common.Result;
//import com.lab_demo.service.AdminService;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//public class AdminController {
////
////    @Autowired
////    private AdminService adminService;
////
////    @GetMapping("/getAdmin")
////    public Result<Admin> findAdminById(@RequestParam(value="id") Integer id) {
////        Admin admin = adminService.findAdminById(id);
////        if (admin == null) {
////            return Result.fail("没有找到！");
////        }else {
////            return Result.success(admin);
////        }
////    }
//
//
//}


package com.lab_demo.controller;

import com.github.pagehelper.PageInfo;
import com.lab_demo.bean.InterviewResult;
import com.lab_demo.bean.InterviewStudent;

import com.lab_demo.bean.Student;
import com.lab_demo.common.Result;
import com.lab_demo.service.AdminService;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
//@Api(tags = "管理员端接口")
@Tag(name="管理员端接口")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    @Operation(summary="管理员登录")
    public Result<?> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        return adminService.login(username, password);
    }

//    @GetMapping("/students/register")
//    @Operation(summary="查看注册学生（分页）")
//    public Result<?> listRegisterStudents(
//            @RequestParam(defaultValue = "1") Integer pageNum,
//            @RequestParam(defaultValue = "10") Integer pageSize
//    ) {
//
//        return adminService.listRegisterStudents(pageNum, pageSize);
//    }
//
//    @GetMapping("/students/apply")
//    @Operation(summary="查看报名学生（分页）")
//    public Result<?> listInterviewStudents(
//            @RequestParam(defaultValue = "1") Integer pageNum,
//            @RequestParam(defaultValue = "10") Integer pageSize
//    ) {
//        return adminService.listInterviewStudents(pageNum, pageSize);
//    }
//
//    @GetMapping("/interview/results")
//    @Operation(summary="查看面试结果（分页）")
//    public Result<?> listInterviewResults(
//            @RequestParam(defaultValue = "2") Integer pageNum,
//            @RequestParam(defaultValue = "5") Integer pageSize
//    ) {
//        return adminService.listInterviewResults(pageNum, pageSize);
//    }



    // 分页查询注册学生
    @GetMapping("/students/register")
    @Operation(summary = "查看注册学生（分页，PageHelper）")
    public Result<PageInfo<Student>> listRegisterStudents(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {

        return Result.success(adminService.listRegisterStudents(pageNum, pageSize));
    }

    // 分页查询报名学生
    @GetMapping("/students/apply")
    @Operation(summary = "查看报名学生（分页，PageHelper）")
    public Result<PageInfo<InterviewStudent>> listApplyStudents(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {

        return Result.success(adminService.listInterviewStudents(pageNum, pageSize));
    }

    // 分页查询面试结果
    @GetMapping("/interview/results")
    @Operation(summary = "查看面试结果（分页，PageHelper）")
    public Result<PageInfo<InterviewResult>> listInterviewResults(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {

        return Result.success(adminService.listInterviewResults(pageNum, pageSize));
    }




    @PutMapping("/student")
    @Operation(summary="修改学生信息")
    public Result<?> updateStudent(@RequestBody Student student) {
        return adminService.updateStudent(student);
    }

    @PostMapping("/student/apply")
    @Operation(summary="添加报名学生")
    public Result<?> addApplyStudent(@RequestBody InterviewStudent interviewStudent) {
        return adminService.addApplyStudent(interviewStudent);
    }

    @DeleteMapping("/student/apply")
    @Operation(summary="删除报名学生")
    public Result<?> deleteApplyStudent(@RequestParam String studentId) {
        return adminService.deleteApplyStudent(studentId);
    }
}
