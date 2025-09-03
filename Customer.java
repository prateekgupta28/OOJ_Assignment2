class Customer{
	int id;
    String name, ticketType;
    static int totalTicket;

    Customer(String name){
        this.name = name;
        ticketType = "Normal";
        this.id = ++totalTicket;
    }

    Customer(String name,String ticketType){
        this.name = name;
        this.ticketType = ticketType;
        this.id = ++totalTicket;
    }

    void showDetails(){
        System.out.println("Customer"+id+" Name:"+name+", Ticket:"+ticketType);
    }

    static void showTotalTicket(){
        System.out.println("Total Ticket Sold: "+totalTicket);
    }

    public static void main(String[] args) {
        Customer c1 = new Customer("Rahul");
        Customer c2 = new Customer("Pooja", "Preminum");
        Customer c3 = new Customer("Amit");
        c1.showDetails();
        c2.showDetails();
        c3.showDetails();
        showTotalTicket();
    }
}
