class Student{
    String name;
    int marks;
    static int totalStudents;

    Student(String name,int marks){
        this.name = name;
        this.marks = marks;
        totalStudents++;
    }
	
	void setMarks(int marks){
		this.marks = marks;
	}
	
	int getMars(){
		return marks;
	}
	
    void showMarks(){
        System.out.println("Student "+name+" Passed?"+isPassed());
    }
    boolean isPassed(){
        if(marks>=35){
            return true;
        } else {
            return false;
        }
    }

    static void showTotalStudents(){
        System.out.println("Total students: "+totalStudents);
    }

}
public class MarkCalculator {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul", 78);
        Student s2 = new Student("Pooja", 34);
        Student s3 = new Student("Amit", 65);
        s1.showMarks();
        s2.showMarks();
        s3.showMarks();
        Student.showTotalStudents();
    }
}
