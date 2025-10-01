package com.jimmy.demo_usermgmt.exception;

import com.jimmy.demo_usermgmt.pojo.ResponseMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  // 全局异常处理器
public class GlobalExceptionHandlerAdvice {

    Logger log = LoggerFactory.getLogger(GlobalExceptionHandlerAdvice.class);

    @ExceptionHandler({Exception.class})  // 异常处理方法, {Exception.class}表示处理所有异常
    public ResponseMessage handleException(Exception e, HttpServletRequest request, HttpServletResponse response) {
        // 记录日志，异常统一反馈500返回码，具体信息记录到日志里
        log.error("统一异常: " + e);
        return new ResponseMessage(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "服务异常", null);
    }

}
