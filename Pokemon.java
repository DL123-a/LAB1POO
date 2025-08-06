package lab1;


import java.util.Scanner;

class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private Habilidad habilidad;
    private boolean habilidadActiva;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, Habilidad habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
        this.habilidadActiva = false;
    }

    public static Pokemon crearPokemonDesdeTeclado(Scanner sc) {
        System.out.print("Nombre del Pokémon: ");
        String nombre = sc.nextLine();

        System.out.print("Tipo (Fuego, Agua, Planta, Eléctrico): ");
        String tipo = sc.nextLine();

        System.out.print("Ataque base: ");
        int ataque = Integer.parseInt(sc.nextLine());

        System.out.print("Defensa base: ");
        int defensa = Integer.parseInt(sc.nextLine());

        System.out.print("Nombre de la habilidad: ");
        String nombreHab = sc.nextLine();

        System.out.print("Efecto (+Ataque, +Defensa, -Ataque rival): ");
        String efecto = sc.nextLine();

        System.out.print("Valor del efecto: ");
        int valor = Integer.parseInt(sc.nextLine());

        System.out.print("Probabilidad de activación (0-100): ");
        int prob = Integer.parseInt(sc.nextLine());

        Habilidad habilidad = new Habilidad(nombreHab, efecto, valor, prob);
        return new Pokemon(nombre, tipo, ataque, defensa, habilidad);
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public Habilidad getHabilidad() { return habilidad; }

    public boolean activarHabilidad() {
        int chance = (int)(Math.random() * 100);
        return chance < habilidad.getProbabilidad();
    }

    public void setHabilidadActiva(boolean activa) {
        this.habilidadActiva = activa;
    }

    public boolean isHabilidadActiva() {
        return habilidadActiva;
    }
}
