public class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String accountHolder){
        this.accountHolder = accountHolder;
    }

    void setBalance(double balance){
        this.balance = balance;
    }
	
	double getBalance(){
		return balance;
	}
    void showDetails(){
        System.out.println("AccountHolder : "+accountHolder+", balance : "+balance);
    }
    void deposite(double amount){
        balance = balance + amount;
    }
    void withdraw(double amount){
        if(balance>amount)
            balance -= amount;
        else 
            System.out.println("Insufficient balance");
    }
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Prashant");
        b1.setBalance(10000);
        b1.showDetails();
        b1.deposite(500);
        b1.showDetails();
    }
}
