
public class Student {
	int id;
	String name;
	int age;
	public void setStudent() {
		this.id=1;
		this.name="Kumar";
		this.age=34;
	}
	public void setStudent(int id, String name,int age) {
		this.id=id;
		this.name=name;
		this.age=age;
		
	}
	
	public void getStudent() {
		System.out.println("Id:- "+this.id+" Name:- "+this.name+" age:- "+this.age);
	}
	public static void main(String[] args) {
		Student stu=new Student();
		stu.setStudent();
		stu.getStudent();
		
		Student s=new Student();
		s.setStudent(07,"Rohan",20);
		s.getStudent();
		
	}

}
