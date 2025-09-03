class TeaCup{
	String teaType;
	int id;
	static int totalCups;
	
	TeaCup(String teaType){
		this.teaType = teaType;
		this.id = ++totalCups;
	}
	
	String getTeaType(){
		return teaType;
	}
	
	void show(){
		System.out.println("Cup"+id+" type: "+teaType);
	}
	
	static void showTotalCups(){
		System.out.println("Total cups made: "+totalCups);
	}
}

class CounterCup{
	public static void main(String args[]){
		TeaCup t1 = new TeaCup("Masala Tea");
		TeaCup t2 = new TeaCup("Green Tea");
		TeaCup t3 = new TeaCup("Ginger Tea");
		t1.show();
		t2.show();
		t3.show();
		TeaCup.showTotalCups();	
	}
}