package ecoreserva;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ReservaNatural reserva =
                new ReservaNatural();

        reserva.agregarHabitat(
                new Habitat("Selva")
        );

        Veterinario vet =
                new Veterinario("Carlos");

        reserva.agregarVeterinario(vet);



        List<Animal> animales =
                new ArrayList<>();

        Mamifero leon =
                new Mamifero(
                        "Leon",
                        5
                );

        Ave aguila =
                new Ave(
                        "Aguila",
                        3
                );

        animales.add(leon);
        animales.add(aguila);



        for(Animal a : animales){

            a.alimentar();

            a.emitirSonido();

            System.out.println();

        }

        leon.aplicarVacuna("Rabia");

    }

}