package practice.studentregister;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Register {

    private List<Student> register;

    public Register() {
        this.register = new ArrayList<>();
    }

    public void registerStudent(String name, int age, String id) throws DuplicateStudentException {

        validateStudentData(name, age, id);

        if(isStudentRegistered(id)) {
            throw new DuplicateStudentException("El estudiante ya existe en el registro");
        }

        register.add(new Student(name, age, id));
        System.out.println("Usuario registrado correctamente");
    }

    public boolean isStudentRegistered(String id) {
        for (Student student: register) {
            if (student.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public void validateStudentData(String name, int age, String id) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (age < 17 || age > 100) {
            throw new IllegalArgumentException("La edad tiene que estar entre los 17 y los 100 anos");
        }
        if(!id.matches("^[A-Z]\\d{5}$")) {
            throw new IllegalArgumentException("El id no cumple con un id de estudiante");
        }
    }

    public void removeStudent(String id) throws StudentNotFoundException {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id no puede estar vacio");
        }

        Iterator<Student> iterator = register.iterator();

        while (iterator.hasNext()) {
            if (iterator.next().getId().equals(id)) {
                iterator.remove();
                System.out.println("El estudiante fue eliminado");
                return;
            }
        }

        throw new StudentNotFoundException("El estudiante no existe");
    }

    public void showAllStudents() {
        for (Student student: this.register) {
            System.out.println(student.toString());
        }
    }


}
