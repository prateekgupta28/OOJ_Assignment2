class Passenger{
	String name,seatType;
	int id,age;
	static int totalTicket;
	
	Passenger(String name,int age){
		this.id = ++totalTicket;
		this.name = name;
		this.age = age;
		this.seatType = "General";
	}
	
	Passenger(String name,int age,String seatType){
		this.id = ++totalTicket;
		this.name = name;
		this.age = age;
		this.seatType = seatType;
	}
	
	void getPassengerDeatils(){
		System.out.println("Passenger"+id+": Name "+name+", Age: "+age+", Seat: "+seatType);
		
	}
	
	static void getTotalPassenger(){
		System.out.println("Total Passenger Booked: "+totalTicket);
	}
	
	public static void main(String args[]){
		Passenger p1 = new Passenger("Ravi",25);
		Passenger p2 = new Passenger("Anita",30,"AC Sleeper");
		Passenger p3 = new Passenger("Suresh",40);
		p1.getPassengerDeatils();
		p2.getPassengerDeatils();
		p3.getPassengerDeatils();
		getTotalPassenger();
	}
	
}