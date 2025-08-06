package lab1;


import java.util.ArrayList;
public class Entrenador {
    private String nombre;
    private ArrayList<Pokemon> pokemones;
    private int rondasGanadas;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.pokemones = new ArrayList<>();
        this.rondasGanadas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Pokemon> getPokemones() {
        return pokemones;
    }

    public void agregarPokemon(Pokemon p) {
        if (pokemones.size() < 4) {
            pokemones.add(p);
        }
    }

    public void ganarRonda() {
        rondasGanadas++;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }
}

    
