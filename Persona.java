/**
 * Clase encargada de gestionar el registro, almacenamiento y búsqueda
 * de los estudiantes dentro del sistema mediante un arreglo dinámico.
 * * @author Lenin Gualoto
 * @author Pablo Cevallos
 * @version 1.0
 */
public abstract class Persona {

    private String nombre;
    private String cedula;

    public Persona(String nombre,String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setNombre( String nombre) {
        this.nombre = nombre;
    }

    public void setCedula( String cedula) {
        this.cedula = cedula;
    }

    public abstract void mostrar();
}