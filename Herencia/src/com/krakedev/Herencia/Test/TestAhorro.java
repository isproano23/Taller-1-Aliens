package com.krakedev.Herencia.Test;

import com.krakedev.Herencia.Hija;
import com.krakedev.Herencia.Hijo;
import com.krakedev.Herencia.Padre;

public class TestAhorro {
    public static void main(String[] args) {
        Padre padre = new Padre(2, 5, "Carlos");
        Hijo hijo = new Hijo(3, 4, "Juan");
        Hija hija = new Hija(1, 6, "María");

        padre.ahorrar(100);
        hijo.ahorrar(100);
        hija.ahorrar(100);

        System.out.println(padre);
        System.out.println(hijo);
        System.out.println(hija);
    }
}

