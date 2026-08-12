package payslip;

public class Employee {
	int empId;
    String name;
    String designation;
    double salary;

    Employee(int empId,String name,String designation,double salary) {
        this.empId=empId;
        this.name=name;
        this.designation=designation;
        this.salary=salary;
    }
    void calculateSalary() {
        System.out.println("Salary:"+salary);
    }
}
