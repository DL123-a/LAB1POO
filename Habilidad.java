package lab1;


class Habilidad {
    private String nombre;
    private String efecto;
    private int valor;
    private int probabilidad;

    public Habilidad(String nombre, String efecto, int valor, int probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.valor = valor;
        this.probabilidad = probabilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEfecto() {
        return efecto;
    }

    public int getValor() {
        return valor;
    }

    public int getProbabilidad() {
        return probabilidad;
    }
}

