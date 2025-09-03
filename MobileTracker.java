class Mobile{
	int id;
	String model;
	static int totalMobiles;
	
	Mobile(String model){
		this.model = model;
		this.id = ++totalMobiles;
	}
	int getID(){
		return id;
	}
	String getModel(){
		return model;
	}
	
	static void showTotalMobiles(){
		System.out.print("Total mobiles in stock: "+totalMobiles);
	}
}

class MobileTracker{
	public static void main(String args[]){
		Mobile m1 = new Mobile("Samsung Galaxy M32");
		Mobile m2 = new Mobile("Redmi Note 12");
		System.out.println("Mobile"+m1.id+" model="+m1.getModel());
		System.out.println("Mobile"+m2.id+" model="+m2.getModel());
		Mobile.showTotalMobiles();
	}
}