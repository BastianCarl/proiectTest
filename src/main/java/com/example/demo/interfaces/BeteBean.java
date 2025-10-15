package com.example.demo.interfaces;

import com.example.demo.sealed.Japanese;
import org.springframework.stereotype.Component;

@Component(value = "Bete")
public class BeteBean implements MethodBean {
    @Override
    public void compute(){
        System.err.println("Calculez folosing metoda " + BeteBean.class);
    }
}
