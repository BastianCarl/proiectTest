package com.example.demo.sealed;
import java.util.Arrays;

public sealed abstract class MethodSealed permits Japanese, Bete, Socotitoare{
    public abstract void compute();
    public static void compute(String methodName) throws NoSuchMethodException {
        Class<?> cls = MethodSealed.class;
        MethodSealed instance = Arrays.stream(cls.getPermittedSubclasses())
                .filter(p -> p.getName().contains(methodName))
                .findFirst()
                .map(p -> {
                    try {
                        return (MethodSealed) p.getConstructor().newInstance();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .orElseThrow(() -> new IllegalArgumentException("No subclass found: " + methodName));
        instance.compute();
        }
}


