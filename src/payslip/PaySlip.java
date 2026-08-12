package payslip;

public class PaySlip extends Employee {
    double houseAllowance;
    double bonus;
    double deduction;
    double totalSalary;
    PaySlip(int empId, String name, String designation, double salary) {
        super(empId, name, designation, salary);
    }
    @Override
    void calculateSalary() {

        houseAllowance=salary*0.10;
        bonus=salary*0.05;
        deduction=salary*0.03;

        totalSalary = salary+houseAllowance+bonus-deduction;
        System.out.println("Total Salary: " + totalSalary);
	    }
	}
