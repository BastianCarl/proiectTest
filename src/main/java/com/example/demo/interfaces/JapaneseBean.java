package com.example.demo.interfaces;
import org.springframework.stereotype.Component;

@Component(value = "Japanese")
public class JapaneseBean implements MethodBean {
    @Override
    public void compute(){
        System.err.println("Calculez folosing metoda " + JapaneseBean.class);
    }
}
