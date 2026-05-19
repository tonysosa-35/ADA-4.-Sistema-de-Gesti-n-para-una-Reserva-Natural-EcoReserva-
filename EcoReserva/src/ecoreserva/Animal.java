package ecoreserva;

public abstract class Animal {

    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        setEdad(edad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if(nombre != null && !nombre.isEmpty()){
            this.nombre = nombre;
        }

    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {

        if(edad >= 0){
            this.edad = edad;
        }

    }

    public abstract void alimentar();

    public abstract void emitirSonido();

}