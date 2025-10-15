package com.example.demo.interfaces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BeanManager {

    @Autowired
    private ApplicationContext applicationContext;

    public void compute(String methodName) {
        MethodBean bean = (MethodBean) applicationContext.getBean(methodName);
        bean.compute();
    }
}
