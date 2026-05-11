import java.util.ArrayList;

public class SistemaRegistro {

    // AQUI SE GUARDAN LOS USUARIOS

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