public class EmployeeID {
    int id , basicSalary, netSalary;
    String name;
	static int counter = 1001;

    EmployeeID(){
        this.name = "Unknown";
        this.basicSalary = 20000;
        this.id = counter++;
    }

    EmployeeID(String name, int basicSalary){
        this.name = name;
        this.basicSalary = basicSalary;
        this.id = counter++;
    }
	
	int getId(){
		return id;
	}
	
	int getBasicSalary(){
		return basicSalary;
	}
	
	String getName(){
		return name;
	}
	
	int netSalary(){
		return netSalary;
	}
    void showDetails(){
        System.out.println("Name:"+name+", id:"+id+" Salary:"+basicSalary+", Net Salary:"+calculateNetSalary());
    }
    int calculateNetSalary(){
        netSalary = basicSalary+(((basicSalary)/10)+((basicSalary*5)/100)-((basicSalary*2)/100));
        return netSalary;
    }
    public static void main(String[] args) {
        EmployeeID e1 = new EmployeeID();
        e1.showDetails();
        EmployeeID e2 = new EmployeeID("Anuj", 50000);
        e2.showDetails();
    }
}
