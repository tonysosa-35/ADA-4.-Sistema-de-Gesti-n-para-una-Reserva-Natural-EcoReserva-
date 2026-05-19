package ecoreserva;

public class Mamifero extends Animal implements IVacunable {

    public Mamifero(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void alimentar() {
        System.out.println(getNombre()+" esta comiendo alimento para mamiferos");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" hace sonido de mamifero");
    }

    @Override
    public void aplicarVacuna(String tipoVacuna) {

        System.out.println(
                getNombre()+" recibio vacuna "+tipoVacuna
        );

    }

}