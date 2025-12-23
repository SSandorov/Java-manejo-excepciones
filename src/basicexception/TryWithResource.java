package basicexception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResource {
    public static void main(String[] args) {

        //* Solo vamos a ejecutar el bloque del try si encuentra el archivo
        //! El BufferedReader se cierra automaticamente cuando es definido como un
        //! try with resource
        try (BufferedReader reader = new BufferedReader(new FileReader("src/basicexception/file.txt"))){
            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("El archivo no fue encontrado");
        } catch (IOException ex) {
            System.out.println("Error de lectura");
        }
    }
}
