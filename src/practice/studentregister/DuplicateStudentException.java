package practice.studentregister;

public class DuplicateStudentException extends Exception {

    /**
     * Creates a new instance of <code>DuplicateStudentException</code> without detail message.
     */
    public DuplicateStudentException() {
    }


    /**
     * Constructs an instance of <code>DuplicateStudentException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public DuplicateStudentException(String msg) {
        super(msg);
    }
}
