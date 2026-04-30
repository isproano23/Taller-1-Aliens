package com.krakedev.aliens;

public class Aliens {
    
    private int tamanio;
    private String color;
    private int numeroOjos;
    private int numeroBrazos;
    private int numeroPies;
    private double preciExtremidad;
    private double precioOjos;
    private double precioCuerpo;
    private double precioTotal = 0;

    public Aliens(int tamanio, String color) {
        if (tamanio < 5) {
            this.tamanio = 5;
        } else if (tamanio > 30) {
            this.tamanio = 30;
        } else {
            this.tamanio = tamanio;
        }
        this.color = color;
    }

    public double calcularPrecioCuerpo() {
        this.precioCuerpo = 0.20 * tamanio;
        return this.precioCuerpo;
    }

    public double calcularPrecioExtremidades() {
        this.preciExtremidad = 0.10 * tamanio;
        return this.preciExtremidad;
    }

    public double calcularPrecioOjos() {
        this.precioOjos = 0.05 * tamanio;
        return this.precioOjos;
    }

    // Nuevo método: calcula el precio total
    public void calcularPrecioTotal() {
        this.precioTotal = calcularPrecioCuerpo() +
                           (numeroBrazos + numeroPies) * calcularPrecioExtremidades() +
                           numeroOjos * calcularPrecioOjos();
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    // Métodos de agregar actualizan precioTotal automáticamente
    public boolean agregarBrazos(int cantidad) {
        int totalExtremidades = numeroBrazos + numeroPies;
        if (totalExtremidades + cantidad > 10) {
            return false;
        } else {
            numeroBrazos += cantidad;
            return true;
        }
    }

    public boolean agregarPiernas(int cantidad) {
        int totalExtremidades = numeroBrazos + numeroPies;
        if (totalExtremidades + cantidad > 10) {
            return false;
        } else {
            numeroPies += cantidad;
            calcularPrecioTotal(); 
            return true;
        }
    }

    public boolean agregarOjos(int cantidad) {
        int limite;
        if (tamanio >= 5 && tamanio <= 10) {
            limite = 3;
        } else if (tamanio > 10 && tamanio <= 20) {
            limite = 5;
        } else {
            limite = 7;
        }

        if (numeroOjos + cantidad > limite) {
            return false;
        } else {
            numeroOjos += cantidad;
            calcularPrecioTotal(); // recalcular precio total
            return true;
        }
    }

    // Getters
    public int getTamanio() { return tamanio; }
    public String getColor() { return color; }
    public int getNumeroOjos() { return numeroOjos; }
    public int getNumeroBrazos() { return numeroBrazos; }
    public int getNumeroPies() { return numeroPies; }
    public double getPreciExtremidad() { return preciExtremidad; }
    public double getPrecioOjos() { return precioOjos; }
    public double getPrecioCuerpo() { return precioCuerpo; }

    public void imprimir() {
        String mensaje = "Tamanio: " + tamanio + " Color: " + color +
                         " Precio Extremidad: " + preciExtremidad +
                         " Precio Ojos: " + precioOjos +
                         " Precio Cuerpo: " + precioCuerpo +
                         " Precio Total: " + precioTotal;
        System.out.println(mensaje);
    }
}
