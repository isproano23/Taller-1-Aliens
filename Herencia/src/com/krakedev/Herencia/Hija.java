package com.krakedev.Herencia;

public class Hija extends Padre {

    public Hija(int defectos, int virtudes, String nombre) {
        super(defectos, virtudes, nombre);
    }

    // Hija ahorra igual que el Padre (100%)
    @Override
    public void ahorrar(double monto) {
        setTotalAhorrado(getTotalAhorrado() + monto);
        System.out.println(getNombre() + " ahorra: " + monto);
    }
}

