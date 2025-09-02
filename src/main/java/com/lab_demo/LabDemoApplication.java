package com.lab_demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;


@SpringBootApplication
@MapperScan("com.lab_demo.mapper")
public class LabDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabDemoApplication.class, args);
    }

}



//package com.lab_demo;
//
//import org.mybatis.spring.annotation.MapperScan;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//@MapperScan("com.lab_demo.mapper") // 扫描 Mapper 接口
//public class LabDemoApplication {
//    public static void main(String[] args) {
//        SpringApplication.run(LabDemoApplication.class, args);
//        System.out.println("=====================================");
//        System.out.println("实验室纳新系统启动成功！");
//        System.out.println("Swagger 文档：http://localhost:8080/swagger-ui/index.html");
//        System.out.println("=====================================");
//    }
//}
