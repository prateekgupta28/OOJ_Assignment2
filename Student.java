public class Student {
    int rollno,marks;
    String name;

    void setValue(int rollno,int marks, String name){
        this.rollno = rollno;
        this.marks = marks;
        this.name = name;
    }
	
	void setMarks(int marks){
		this.marks = marks;
	}
	
	int getMarks(){
		return marks;
	}

    void showDetails(){
        System.out.println("Student name:"+name+", rollno:"+rollno+", marks:"+marks+", Result : "+ calculateGrade(marks));
    }

    String calculateGrade(int marks){
        if(marks>=80){
            return "A";
        } else if(marks>=60 && marks<80){
            return "B";
        } else if(marks>=40 && marks<60){
            return "C";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setValue(101, 100, "Aman");
        s1.showDetails();
        Student s2 = new Student();
        s2.setValue(102, 75, "Ritik");
        s2.showDetails();
    }
}
