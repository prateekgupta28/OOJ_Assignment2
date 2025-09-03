class Employee{
	String name;
	double salary;
	int id,yearOfService;
	static int totalEmployees;
	
	Employee(String name,double salary,int yearOfService){
		this.name = name;
		this.salary = salary;
		this.yearOfService = yearOfService;
		this.id = ++totalEmployees;
	}
	void setName(String name){
		this.name = name;
	}
	
	String getName(){
		return name;
	}
	
	void setSalary(double salary){
		this.salary = salary;
	}
	
	double getSalary(){
		return salary;
	}
	
	void setYearOfService(int yearOfService){
		this.yearOfService = yearOfService;
	}
	
	int getYearOfService(){
		return yearOfService;
	}
	
	void calculateBonus(){
		if(yearOfService>5){
			System.out.println(id+")Employee "+name+" Bonus: "+((salary)/20));
		} else {
			System.out.println(id+")Employee "+name+" Bonus: 0.0");
		}
		
	}
	
	static void showTotalEmployees(){
		System.out.println("Total Employees: "+totalEmployees);
	}
}

class EmployeeSalary{
	public static void main(String args[]){
		Employee e1 = new Employee( "Ravi",150000,6);
		Employee e2 = new Employee( "Anita",120000,3);
		Employee e3 = new Employee( "Suresh",100000,5);
		e1.calculateBonus();
		e2.calculateBonus();
		e3.calculateBonus();
		Employee.showTotalEmployees();
	}
}