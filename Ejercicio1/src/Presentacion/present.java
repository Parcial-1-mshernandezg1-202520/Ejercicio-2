package Presentacion;

import logica.Humano_hombre;
import logica.Humano_mujer;

public class present {
    public static void main(String[] args) throws Exception {
        Humano_hombre h = new Humano_hombre(70, 175, 20, "Carlos", true);
        Humano_mujer m = new Humano_mujer(55, 160, 25, "Ana", true);

        System.out.println("TMB Hombre: " + h.calcular_TMB_humano());
        System.out.println("TMB Mujer: " + m.calcular_TMB_humano());
    }
}
