package com.krakedev.Herencia;

public class Hijo extends Padre {

    public Hijo(int defectos, int virtudes, String nombre) {
        super(defectos, virtudes, nombre);
    }

    // Sobreescribe ahorrar: solo 50%
    @Override
    public void ahorrar(double monto) {
        double ahorro = monto * 0.5;
        setTotalAhorrado(getTotalAhorrado() + ahorro);
        System.out.println(getNombre() + " ahorra: " + ahorro);
    }
}
