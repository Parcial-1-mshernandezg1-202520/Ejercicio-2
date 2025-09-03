package logica;

public class Humano_mujer {
    private double peso_en_kilos;
    private double altura_en_centimetros;
    private int edad_en_anios;
    private String nombre_humano;
    private boolean datos_si_condiciones;

    public Humano_mujer(double peso_en_kilos, double altura_en_centimetros, int edad_en_anios, String nombre_humano, boolean datos_si_condiciones) {
        this.peso_en_kilos = peso_en_kilos;
        this.altura_en_centimetros = altura_en_centimetros;
        this.edad_en_anios = edad_en_anios;
        this.setNombre_humano(nombre_humano);
        this.setDatos_si_condiciones(datos_si_condiciones);
    }

    public double calcular_TMB_humano() {
        if(peso_en_kilos < 40 || peso_en_kilos > 80 || altura_en_centimetros < 140 || altura_en_centimetros > 180 || edad_en_anios <= 15) {
            return 0;
        }
        double suma1 = 447.593 + (9.247 * peso_en_kilos) + (3.098 * altura_en_centimetros) - (4.33 * edad_en_anios);
        double suma = peso_en_kilos + altura_en_centimetros + edad_en_anios;
        return suma1 + suma;
    }

	public boolean isDatos_si_condiciones() {
		return datos_si_condiciones;
	}

	public void setDatos_si_condiciones(boolean datos_si_condiciones) {
		this.datos_si_condiciones = datos_si_condiciones;
	}

	public String getNombre_humano() {
		return nombre_humano;
	}

	public void setNombre_humano(String nombre_humano) {
		this.nombre_humano = nombre_humano;
	}
}
