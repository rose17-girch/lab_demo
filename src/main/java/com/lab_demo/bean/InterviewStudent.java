package com.lab_demo.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@TableName("interview_student")
public class InterviewStudent {
    private Integer id;
    private String name;
    private String email;
    private String intentDirection; // 意向方向
    private String phone;
    private String motto; // 座右铭
    private Date interviewTime; // 面试时间
    private String studentId; // 关联学生学号
    private Date createTime;
    private Date updateTime;
}
