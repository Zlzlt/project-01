package com.itheima.zlz.aop;

import com.itheima.zlz.mapper.OperateLogMapper;
import com.itheima.zlz.pojo.OperateLog;
import com.itheima.zlz.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class OperateLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;


    // 拦截 controller 包及其子包下的所有方法
    @Around("@annotation(com.itheima.zlz.anno.Log)")
    public Object logOperation(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
            long costTime =  endTime - startTime;

            OperateLog olog = new OperateLog();
            olog.setOperateEmpId(getCurrentUserId());
            olog.setOperateTime(LocalDateTime.now());
            olog.setClassName(joinPoint.getTarget().getClass().getName());
            olog.setMethodName(joinPoint.getSignature().getName());
            olog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
            olog.setReturnValue(result !=null?result.toString():"void");
            olog.setCostTime(costTime);

            log.info("操作日志：{}", olog);
            // 保存日志时捕获异常，防止日志保存失败影响主业务流程
            try {
                operateLogMapper.insert(olog);
            } catch (Exception ex) {
                log.error("保存操作日志失败", ex);
            }
            return result;
        }
        private Integer getCurrentUserId() {
            // 请替换为你项目中实际获取当前用户ID的工具类
           return CurrentHolder.getCurrentId();
        }
    }

