package Task3;

public class Main {
    public static void main(String[] args) {
        
        BankAccount myAccount = new BankAccount(1000.00);

        ATM myATM = new ATM(myAccount);
        
        myATM.start();
    }
}
