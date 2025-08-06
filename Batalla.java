package lab1;

import java.util.ArrayList;
import java.util.Scanner;

class Batalla {
    private Entrenador e1;
    private Entrenador e2;
    private Scanner sc;

    public Batalla(Entrenador e1, Entrenador e2) {
        this.e1 = e1;
        this.e2 = e2;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        for (int ronda = 1; ronda <= 4; ronda++) {
            System.out.println("\n Ronda " + ronda);

            Pokemon p1 = elegirPokemon(e1);
            Pokemon p2 = elegirPokemon(e2);

            boolean usarHab1 = elegirAccion(e1, p1);
            boolean usarHab2 = elegirAccion(e2, p2);

            int ataque1 = calcularAtaqueTotal(p1, p2, usarHab1);
            int ataque2 = calcularAtaqueTotal(p2, p1, usarHab2);

            System.out.println(p1.getNombre() + " (" + e1.getNombre() + ") hizo " + ataque1 + " puntos de daño.");
            System.out.println(p2.getNombre() + " (" + e2.getNombre() + ") hizo " + ataque2 + " puntos de daño.");

            if (ataque1 > ataque2) {
                System.out.println("Gana la ronda: " + e1.getNombre());
                e1.ganarRonda();
            } else if (ataque2 > ataque1) {
                System.out.println("Gana la ronda: " + e2.getNombre());
                e2.ganarRonda();
            } else {
                System.out.println("Empate en la ronda.");
            }

            p1.setHabilidadActiva(false);
            p2.setHabilidadActiva(false);
        }
        mostrarGanadorFinal();
    }

    private Pokemon elegirPokemon(Entrenador e) {
        System.out.println(e.getNombre() + ", elige tu Pokémon:");
        ArrayList<Pokemon> lista = e.getPokemones();
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(i + ". " + lista.get(i).getNombre());
        }
        int eleccion = Integer.parseInt(sc.nextLine());
        return lista.remove(eleccion);
    }

    private boolean elegirAccion(Entrenador e, Pokemon p) {
        System.out.println(e.getNombre() + ", elige acción para " + p.getNombre());
        System.out.println("1. Ataque normal");
        System.out.println("2. Usar habilidad especial");
        int opcion = Integer.parseInt(sc.nextLine());
        return opcion == 2;
    }

    private int calcularAtaqueTotal(Pokemon atacante, Pokemon defensor, boolean usarHabilidad) {
        int base = atacante.getAtaque();
        int bonus = 0;
        int contra = 0;

        if (usarHabilidad && atacante.activarHabilidad()) {
            Habilidad h = atacante.getHabilidad();
            System.out.println(atacante.getNombre() + " activó habilidad: " + h.getNombre());
            if (h.getEfecto().equals("+Ataque")) bonus += h.getValor();
            if (h.getEfecto().equals("-Ataque rival")) contra -= h.getValor();
            atacante.setHabilidadActiva(true);
        } else if (atacante.isHabilidadActiva()) {
            Habilidad h = atacante.getHabilidad();
            if (h.getEfecto().equals("+Ataque")) bonus += h.getValor();
            if (h.getEfecto().equals("-Ataque rival")) contra -= h.getValor();
        }

        int tipoMod = calcularEfectividad(atacante.getTipo(), defensor.getTipo());
        int total = base + bonus + tipoMod - defensor.getDefensa() + contra;
        return total;
    }

    private int calcularEfectividad(String tipoAtk, String tipoDef) {
        if (tipoAtk.equals("Fuego") && tipoDef.equals("Planta")) return 20;
        if (tipoAtk.equals("Planta") && tipoDef.equals("Agua")) return 20;
        if (tipoAtk.equals("Agua") && tipoDef.equals("Fuego")) return 20;
        if (tipoAtk.equals("Eléctrico") && tipoDef.equals("Agua")) return 20;

        if (tipoAtk.equals("Fuego") && tipoDef.equals("Agua")) return -10;
        if (tipoAtk.equals("Agua") && tipoDef.equals("Planta")) return -10;
        if (tipoAtk.equals("Planta") && tipoDef.equals("Fuego")) return -10;

        return 0; 
    }

    private void mostrarGanadorFinal() {
        System.out.println("Resultado final");
        System.out.println(e1.getNombre() + " ganó " + e1.getRondasGanadas() + " rondas.");
        System.out.println(e2.getNombre() + " ganó " + e2.getRondasGanadas() + " rondas.");

        if (e1.getRondasGanadas() > e2.getRondasGanadas()) {
            System.out.println("GANADOR DEL TORNEO: " + e1.getNombre());
        } else if (e2.getRondasGanadas() > e1.getRondasGanadas()) {
            System.out.println("GANADOR DEL TORNEO: " + e2.getNombre());
        } else {
            System.out.println("El torneo terminó en empate.");
        }
    }
}