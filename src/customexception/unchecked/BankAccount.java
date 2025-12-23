package customexception.unchecked;

public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    //* En la definicion del metodo no lanzamos la excepcion personalizada cuando
    //* es de tipo unchecked
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new NegativeBalanceException("Fondos insuficientes");
        }

        balance -= amount;

        System.out.println("Extraccion exitosa");
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = null;

        //* Aunque no tuviesemos que lanzar la excepcion en la definicion,
        //* si tenemos que manejarla en la implementacion

        try {
            account = new BankAccount(500);
            account.withdraw(700);
        } catch (NegativeBalanceException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Saldo: " + account.getBalance());
    }

}
