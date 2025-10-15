package com.example.demo.interfaces;
import org.springframework.stereotype.Component;

@Component(value = "Socotitoare")
public class SocotitoareBean implements MethodBean {
    @Override
    public void compute(){
        System.err.println("Calculez folosing metoda " + SocotitoareBean.class);
    }
}
