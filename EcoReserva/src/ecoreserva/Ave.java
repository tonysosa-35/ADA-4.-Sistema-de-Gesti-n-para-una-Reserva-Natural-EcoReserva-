package ecoreserva;

public class Ave extends Animal {

    public Ave(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void alimentar() {

        System.out.println(
                getNombre()+" esta comiendo semillas"
        );

    }

    @Override
    public void emitirSonido() {

        System.out.println(
                getNombre()+" canta"
        );

    }

}