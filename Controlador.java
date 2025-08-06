package lab1;
import java.util.Scanner;

class Controlador {
    public void iniciar(Scanner sc) {
        System.out.print("Ingrese nombre del Entrenador 1: ");
        Entrenador e1 = new Entrenador(sc.nextLine());

        System.out.print("Ingrese nombre del Entrenador 2: ");
        Entrenador e2 = new Entrenador(sc.nextLine());

        System.out.println("Registro de Pokemones para " + e1.getNombre());
        for (int i = 0; i < 4; i++) e1.agregarPokemon(Pokemon.crearPokemonDesdeTeclado(sc));

        System.out.println("Registro de Pokemones para " + e2.getNombre());
        for (int i = 0; i < 4; i++) e2.agregarPokemon(Pokemon.crearPokemonDesdeTeclado(sc));

        Batalla batalla = new Batalla(e1, e2);
        batalla.iniciar();
    }
}

