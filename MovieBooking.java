class Customer{
    String name, ticketType;
    static int totalTicket;

    Customer(String name){
        this.name = name;
        ticketType = "Normal";
        totalTicket++;
    }

    Customer(String name,String ticketType){
        this.name = name;
        this.ticketType = ticketType;
        totalTicket++;
    }

    void showDetails(){
        System.out.println("Customer : Name:"+name+" Ticket:"+ticketType);
    }

    static void showTotalTicket(){
        System.err.println("Total Ticket Sold: "+totalTicket);
    }
}

public class MovieBooking {
    public static void main(String[] args) {
        Customer c1 = new Customer("Rahul");
        Customer c2 = new Customer("Pooja", "Preminum");
        Customer c3 = new Customer("Amit");
        c1.showDetails();
        c2.showDetails();
        c3.showDetails();
        Customer.showTotalTicket();
    }
}
