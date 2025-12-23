package basicexception;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileRead {
    public static void main(String[] args) {
        //* Para poder manajear correctamente el read buffer debemos poner la variable
        //* a nivel global
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("src/basicexception/file.txt"));

            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException ex) {
            System.out.println("Error de lectura");
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("EL archivo se cerro correctamente");
                }
            } catch (IOException ex) {
                System.out.println("Error al cerrar el archivo");
            }
        }
    }
}
