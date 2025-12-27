package com.examly.springapp.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.After;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    
    @Before("execution(* com.examly.springapp.service.*.*(..))")
    public void logBefore() {
        System.out.println("Method execution started");
    }
    
    @After("execution(* com.examly.springapp.service.*.*(..))")
    public void logAfter() {
        System.out.println("Method execution completed");
    }
}