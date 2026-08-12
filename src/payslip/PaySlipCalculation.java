package payslip;

public class PaySlipCalculation{
	 public static void main(String[] args){
		 
	        Employee e1=new PaySlip(101, "Shaisri", "Developer", 30000);
	        System.out.println("Employee Name:"+e1.name);
	        System.out.println("Role of the Employee:"+e1.designation);
	        e1.calculateSalary();
	    }
}
