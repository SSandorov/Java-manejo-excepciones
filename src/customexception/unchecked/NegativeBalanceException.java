package customexception.unchecked;

public class NegativeBalanceException extends RuntimeException {

    /**
     * Creates a new instance of <code>NegativeBalanceException</code> without detail message.
     */
    public NegativeBalanceException() {
    }


    /**
     * Constructs an instance of <code>NegativeBalanceException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public NegativeBalanceException(String msg) {
        super(msg);
    }
}
