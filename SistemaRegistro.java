import java.util.ArrayList;
/**
 * Clase encargada de gestionar el registro, almacenamiento y búsqueda
 * de los estudiantes dentro del sistema mediante un arreglo dinámico.
 * * @author Lenin Gualoto
 * @author Pablo Cevallos
 * @version 1.0
 */
public class SistemaRegistro {

    private ArrayList<Estudiante> lista;

    public SistemaRegistro() {

        lista = new ArrayList<>();
    }

    // AGREGAR USUARIO

    public void agregar(Estudiante e) {

        lista.add(e);
    }

    // BUSCAR USUARIO

    public Estudiante buscar(String cedula) {

        for(Estudiante e : lista) {

            if(e.getCedula()
                    .equals(cedula)) {

                return e;
            }
        }

        return null;
    }

    // MOSTRAR TODOS

    public void mostrarUsuarios() {

        for(Estudiante e : lista) {

            e.mostrar();
        }
    }
}