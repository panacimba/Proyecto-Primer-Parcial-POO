public abstract class Persona {

    private String nombre;
    private String cedula;

    public Persona(String nombre,
                   String cedula) {

        this.nombre = nombre;
        this.cedula = cedula;
    }

    // GETTERS

    public String getNombre() {

        return nombre;
    }

    public String getCedula() {

        return cedula;
    }

    // POLIMORFISMO

    public abstract void mostrar();
}