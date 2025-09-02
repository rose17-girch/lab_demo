package com.lab_demo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private int code;
    private String message;
    private T data;

    public Result(T data) {
        this.code = 200;
        this.message = "success";
        this.data = data;
    }

    public Result(T data, boolean success, String message) {
        if (success) {
            this.code = HttpStatus.OK.value();
            this.message = "success";
        } else {
            this.code = HttpStatus.NOT_FOUND.value();
            this.message = message;
        }
        this.data = data;
    }

    public Result(int code, String message) {
        this.code = code;
        this.message = message;
        this.data = null;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(data);
    }

    public static <T> Result<T> fail(String message) {
        return new Result<>(HttpStatus.NOT_FOUND.value(), message);
    }

    public static <T> Result<T> fail(int code, String message) {
        return new Result<>(code, message);
    }
}



//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.io.Serializable;
//import java.util.HashMap;
//import java.util.Map;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Result<T> implements Serializable {
//    private Integer code;
//    private String message;
//    private T data;
//
//    public Result<T> put(String key, Object value) {
//        if (this.data == null) {
//            this.data = (T) new HashMap<String, Object>();
//        }
//        if (this.data instanceof Map) {
//            ((Map<String, Object>) this.data).put(key, value);
//        }
//        return this;
//    }
//
//
//    public static Result<?> success(){
//        return new Result<>(ResultConstant.SUCCESS.getCode(),ResultConstant.SUCCESS.getMessage(),null);
//    }
//
//    public static <T> Result<T> success(T data){
//        return new Result<>(ResultConstant.SUCCESS.getCode(), ResultConstant.SUCCESS.getMessage(),data);
//    }
//
//    public static <T> Result<T> success(T data,String message){
//        return new Result<>(ResultConstant.SUCCESS.getCode(),message,data);
//    }
//
//    public static <T> Result<T> success(String message){
//        return new Result<>(ResultConstant.SUCCESS.getCode(),message,null);
//    }
//
//    public static <T> Result<T> fail(){
//        return new Result<>(ResultConstant.FAIL.getCode(),ResultConstant.FAIL.getMessage(),null);
//    }
//
//    public static <T> Result<T> fail(Integer code){
//        return new Result<>(code,"fail",null);
//    }
//
//    public static <T> Result<T> fail(Integer code,String message){
//        return new Result<>(code,message,null);
//    }
//
//}