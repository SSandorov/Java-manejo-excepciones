package autocloseable;

public class CustomResource  {

    public static void main(String[] args) {
        //* Como esta clase implementa la interfaz Autocloseable se cierra automaticamente
        try (FakeDBConnection connection = new FakeDBConnection()) {
            connection.fetchData();
            //* No se recomienda manejar la excepcion con una clase tan generica */
        } catch(Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }

    }

}
