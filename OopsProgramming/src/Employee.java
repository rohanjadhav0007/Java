
public class Employee {
	int id;
	String name;
	int salary;
	
	public void setEmployee() {
		id=1;
		name="Tanmay";
		salary=6000;
	}
	public void setEmployee(int id , String name , int salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public void getEmployee() {
		System.out.println("id:- "+id+" Name:- "+name+" Salary:- "+salary);
	}
}
