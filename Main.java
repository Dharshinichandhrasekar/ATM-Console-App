public class Main {
    public static void main(String[] args) {
        Account user = new Account(1234, 1000.0);
        ATM atm = new ATM(user);

        atm.start();
    }
}     