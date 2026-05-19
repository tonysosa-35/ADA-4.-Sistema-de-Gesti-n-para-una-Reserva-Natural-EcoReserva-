package ecoreserva;

import java.util.ArrayList;

public class ReservaNatural {

    private ArrayList<Habitat> habitats;
    private ArrayList<Veterinario> veterinarios;

    public ReservaNatural() {

        habitats = new ArrayList<>();
        veterinarios = new ArrayList<>();

    }

    public void agregarHabitat(Habitat h) {
        habitats.add(h);
    }

    public void agregarVeterinario(Veterinario v) {
        veterinarios.add(v);
    }

}