package com.example.miniproject.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class EmployeeAspect {
    @Before("execution(* com.example.miniproject.service.EmployeeService.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("Đang gọi phương thức: " + methodName);
    }


    @AfterReturning(pointcut = "execution(* com.example.miniproject.service.EmployeeService.*(..))", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        if (result != null) {
            System.out.printf("Phương thức %s trả về %s\n", methodName, result.toString());
        }
    }

    @Around("execution(* com.example.miniproject.service.EmployeeService.*(..))")
    public Object logAfter(ProceedingJoinPoint joinPoint) throws Throwable {
        Long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        Long end = System.currentTimeMillis();
        long duration = end - start;
        System.out.println("Phương thức " + joinPoint.getSignature().getName() + " chạy trong " + duration / 1000 + " ms");
        return result;
    }
}
