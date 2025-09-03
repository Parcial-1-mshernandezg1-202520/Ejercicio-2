package logica;

public class Humano {
    protected double peso_en_kilos;
    protected double altura_en_centimetros;
    protected int edad_en_anios;
    protected String nombre_humano;
    protected boolean datos_si_condiciones;

    public Humano(double peso_en_kilos, double altura_en_centimetros, int edad_en_años, String nombre_humano, boolean datos_si_condiciones) {
        this.peso_en_kilos = peso_en_kilos;
        this.altura_en_centimetros = altura_en_centimetros;
        this.edad_en_anios = edad_en_años;
        this.nombre_humano = nombre_humano;
        this.datos_si_condiciones = datos_si_condiciones;
    }

    public double getPeso_en_kilos() {
        return peso_en_kilos;
    }

    public double getAltura_en_centimetros() {
        return altura_en_centimetros;
    }

    public int getEdad_en_años() {
        return edad_en_anios;
    }

    public String getNombre_humano() {
        return nombre_humano;
    }

    public boolean datos_si_condiciones() {
        return datos_si_condiciones;
    }
}
