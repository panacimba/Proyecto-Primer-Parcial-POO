/**
 * Clase encargada de gestionar el registro, almacenamiento y búsqueda
 * de los estudiantes dentro del sistema mediante un arreglo dinámico.
 * * @author Lenin Gualoto
 * @author Pablo Cevallos
 * @version 1.0
 */

public class Estudiante extends Persona {

    private String carrera;

    public Estudiante(String nombre,String cedula,String carrera) {
        super(nombre, cedula);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera( String carrera) {
        this.carrera = carrera;
    }

    @Override
    public void mostrar() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Cedula: " + getCedula());
        System.out.println("Carrera: " + getCarrera());
    }
}