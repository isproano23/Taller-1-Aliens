package com.krakedev.Herencia.Test;

import com.krakedev.Herencia.Hijo;

public class TestHijo {

    public static void main(String[] args) {
        
        // Instanciamos Hijo con defectos, virtudes y nombre
        Hijo hijo = new Hijo(1, 2, "Isaac");
        
        // Probamos el método ahorrar
        hijo.ahorrar(100);
        
        // Mostramos el estado del objeto
        System.out.println(hijo);
    }
}

