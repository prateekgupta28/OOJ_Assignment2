public class BankAccountInit {
	int id;
    String name;
    double balance;
    static float interestRate;
	static int count;

    static{
        interestRate = 4.0f;
    }
	void setName(String name){
		this.name = name;
		this.id = ++count;
	}
	
	String getName(){
		return name;
	}
	
    void setBalance(double balance){
        this.balance = balance;
    }
	
	double getBalance(){
		return balance;
	}
	
    void showDetails(){
        System.out.println("Account"+id+" Name:"+name+", Balance="+balance+", Interest Rate="+interestRate+"%");
    }
	
    public static void main(String[] args) {
        BankAccountInit b1 = new BankAccountInit();
        BankAccountInit b2 = new BankAccountInit();
        b1.setName("Rohit");
		b1.setBalance(5000);
        b2.setName("Priya");
		b2.setBalance(15000);
        b1.showDetails();
        b2.showDetails();
    }
}
