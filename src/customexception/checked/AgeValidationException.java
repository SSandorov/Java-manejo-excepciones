package customexception.checked;

//* Extendemos de la clase Excepcion porque es de tipo Checked, por lo tanto, nos avisara de cuando
//* hay que manejar las excepciones */
public class AgeValidationException extends Exception {

    /**
     * Creates a new instance of <code>AgeValidationException</code> without detail message.
     */
    public AgeValidationException() {
    }


    /**
     * Constructs an instance of <code>AgeValidationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public AgeValidationException(String msg) {
        super(msg);
    }
}
