public class SchoolFee {
	int id;
    String name, className;
    static int tutionFee,count;

    static{
        tutionFee = 30000;
        System.out.println("School Tution Fee Initiated : "+tutionFee);
    }
    void setValue(String name, String className){
		this.id = ++count;
        this.name = name;
        this.className = className;
    }

    void showDetails(){
        System.out.println("Student"+id+" Name:"+name+", Class="+className+", Tution Fee="+tutionFee);
    }

    public static void main(String[] args) {
        SchoolFee s1 = new SchoolFee();
        SchoolFee s2 = new SchoolFee();
        s1.setValue("Anjali", "10th");
        s2.setValue("Vikram", "12th");
        s1.showDetails();
        s2.showDetails();
    }
}
