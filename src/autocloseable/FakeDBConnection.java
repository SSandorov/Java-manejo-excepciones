package autocloseable;

//* Cuando implementamos la interfaz AutoCloseable estamos diciendo que vamos
//* a emplear el try with resources y que se cerrara automaticamente
public class FakeDBConnection implements AutoCloseable {

    public FakeDBConnection() {
        System.out.println("Conexion establecida");
    }

    public void fetchData() {
        System.out.println("Obteniendo informacion de la DB");
    }

    //* Es el metodo obligatorio de la interfaz Autocloseable para cerrar
    //* automaticamente
    @Override
    public void close() throws Exception {
        System.out.println("Conexion cerrada correctamente");
    }

}
