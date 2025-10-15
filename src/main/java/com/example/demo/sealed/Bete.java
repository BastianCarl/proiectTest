package com.example.demo.sealed;

public final class Bete extends MethodSealed {
    @Override
    public void compute(){
        System.err.println("Calculez folosing metoda " + Bete.class.getSimpleName());
    }
}
