package encapsulation;

public class Employee {

	int empId;
	String empName;
	String empDept;
	
	public void setEmployee(int empId,String empName,String empDept) {
		empId = empId;
		empName = empName;
		empDept = empDept;
	}
	
	public void getEmployee() {
		System.out.println("Employee Id is : "+empId);
		System.out.println("Employee Name is : "+empName);
		System.out.println("Employee Dept is : "+empDept);
	}
}
