package com.lab_demo.bean;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Data
@NoArgsConstructor
public class Admin {
    private Integer id;
    @Getter
    private String username;
    @Setter
    @Getter
    private String password;
    private String phone;
    private Date createTime;
    private Date updateTime;
}
