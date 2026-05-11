public class Estudiante extends Persona {

    private String carrera;

    public Estudiante(String nombre,
                       String cedula,
                       String carrera) {

        super(nombre, cedula);

        this.carrera = carrera;
    }

    public String getCarrera() {

        return carrera;
    }

    @Override
    public void mostrar() {

        System.out.println(
                "\nNombre: " + getNombre());

        System.out.println(
                "Cedula: " + getCedula());

        System.out.println(
                "Carrera: " + carrera);
    }
}