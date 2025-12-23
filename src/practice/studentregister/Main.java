package practice.studentregister;

public class Main {
    public static void main(String[] args) {

        Register register = new Register();

        try {
            register.registerStudent("Horacio, Perez", 25, "A12345");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            register.registerStudent("Horacio, Garcia", 15, "A12345");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            register.registerStudent("Gabriel, Garcia", 25, "12345");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            register.registerStudent("Gabriel, Garcia", 25, "A12345");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } 
        try {
            register.registerStudent("", 25, "A12345");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            register.removeStudent("A999999");
        //* Utilizamos el exception para coger todos los tipos de errores
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Finished");
    }
}
