package basicexception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TryWithMultipleResources {
    public static void main(String[] args) {

        //* Podemos pasar multiples recursos al bloque de try
        try (
            BufferedReader reader = new BufferedReader(new FileReader("src/basicexception/file.txt"));
            BufferedReader reader2 = new BufferedReader(new FileReader("src/basicexception/file2.txt"));
        ){
            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("Reader 2: " + reader2.readLine());
        } catch (FileNotFoundException ex) {
            System.out.println("El archivo no fue encontrado");
        } catch (IOException ex) {
            System.out.println("Error de lectura");
        }
    }
}
