package com.example.demo.enums;
public enum MethodEnum {
    SOCOTITOARE,
    BETE,
    JAPANESE;
    public static void compute(MethodEnum methodEnum) {
        switch (methodEnum) {
            case BETE -> MethodEnum.BETE.computeBete();
            case JAPANESE -> MethodEnum.JAPANESE.computeJapanese();
            case SOCOTITOARE -> MethodEnum.SOCOTITOARE.computeSocotitoare();
        }
    }
    private void computeSocotitoare() {
        System.err.println("Calculez folosing metoda " + SOCOTITOARE.name());
    }

    private void computeBete() {
        System.err.println("Calculez folosing metoda " + BETE.name());
    }

    private void computeJapanese() {
        System.err.println("Calculez folosing metoda " + JAPANESE.name());
    }

}
