package customexception.checked;

public class AgeValidator {
    public static void main(String[] args) {
        Person person = null;
        //* Implementamos el metodo que lanza la excepcion
        try {
            person = Person.createPerson("Juan", 17);
            System.out.println(person);
        } catch (AgeValidationException e) {
            System.out.println("Excepcion: " + e.getMessage());
        }

    }
}
