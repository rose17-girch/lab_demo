package com.lab_demo.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

    @Data
    @NoArgsConstructor
    @TableName("interview_result")
    public class InterviewResult {
        private Integer id;
        private String studentId; // 关联学生学号
        private String studentName;
        private String status; // 面试结果状态
        private Date createTime;
        private Date updateTime;
    }


