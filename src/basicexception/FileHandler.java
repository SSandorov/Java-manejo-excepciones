package basicexception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileHandler {
    public static void main(String[] args) {
        //* En la implementacion manejamos la excepcion
        try {
            readFile("src/fileexception/file.txt");
        } catch (FileNotFoundException e) {
            System.out.println("El archivo no existe");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Fin");
    }

    //* En la definicion lanzamos la excepcion
    public static void readFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        System.out.println("El archivo fue abierto con exito");
        reader.close();
    }
}
