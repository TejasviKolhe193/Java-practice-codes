package encapsulation;

public class EmployeeMain {

	public static void main(String[] args) {
		 Employee e1 = new Employee();
		 e1.empId = 100;
		 e1.empName = "Abcd";
		 e1.empDept = "IT";
		 
		 System.out.println("Employee id is : "+e1.empId);
		 System.out.println("Employee name is : "+e1.empName);
		 System.out.println("Employee department is : "+e1.empDept);
		 
		 Employee e2 = new Employee();
		 e2.empId = 101;
		 e2.empName = "Efgh";
		 e2.empDept = "HR";
		 
		 System.out.println("Employee id is : "+e2.empId);
		 System.out.println("Employee name is : "+e2.empName);
		 System.out.println("Employee department is : "+e2.empDept);
		 
		 Employee e3 = new Employee();
		 e3.empId = 103;
		 e3.empName = "Xyz";
		 e3.empDept = "ITI";
		 
		 System.out.println("Employee id is : "+e3.empId);
		 System.out.println("Employee name is : "+e3.empName);
		 System.out.println("Employee department is : "+e3.empDept);

	}

}
