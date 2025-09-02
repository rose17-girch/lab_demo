package com.lab_demo.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

    @Data
    @NoArgsConstructor
    @TableName("student")
    public class Student {
        private Integer id;
        private String password;
        private String name;
        private String major;
        private String studentId; // 学号
        private String phone;
        private String email;
        private Date createTime;
        private Date updateTime;
    }


