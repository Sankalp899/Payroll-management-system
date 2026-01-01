package JavaPRoject2;

import java.util.ArrayList;

abstract class Employee{
	
	private String name;
	
	private int id;
	
	public Employee(String name , int id) {
		this.name = name;
		this.id = id;
	}
	
	public String getName() {
	   return name ;
	}
	
	public int  getId() {
		return id;
	}
	
	public abstract double calculateSalary();
	
	@Override
	public String toString() {
		return "Employee[Name="+name+",Id="+id+", salary="+calculateSalary()+"]";
	}
}

class fullTimeEmp extends Employee{
	private double monthlySalary;
	
	
	public fullTimeEmp(String name , int id, double monthlySalary) {
		super(name, id);
		this.monthlySalary = monthlySalary;
	}
	
	
	@Override
	
	public double calculateSalary() {
		return monthlySalary;
	}
}


class PartTimeEmp extends Employee{
	private int hoursWorked;
	private double hourlyRate;
	
	public PartTimeEmp(String name , int id , int hoursWorked, double hourlyRate) {
		super(name, id);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}
	
	@Override
	public double calculateSalary() {
		return hoursWorked * hourlyRate;
	}
}



class PayrollSystem{
	private ArrayList<Employee> employeeList;
	
	public PayrollSystem() {
		employeeList = new ArrayList<>();
	}
	
	public void addEmployee(Employee employee) {
		employeeList.add(employee);
	}
	public void removeEmployee(int id) {
		Employee employeeToRemove = null;
	    for(Employee employee : employeeList) {
	    	if(employee.getId()==id) {
	    		employeeToRemove = employee;
	    		break;
	    	}
	    }
	    if(employeeToRemove != null) {
	    	employeeList.remove(employeeToRemove);
	    }
	}
	
	public void displayEmp() {
		for(Employee employee : employeeList) {
			System.out.println(employee);
		}
	}
}

public class Main {
   public static void main(String args[]) {
	   PayrollSystem payrollSystem = new PayrollSystem();
	   fullTimeEmp emp1 = new fullTimeEmp("Sankalp",1,30000.0);
	   PartTimeEmp emp2 = new PartTimeEmp("Vinu",2,40,100);
	   
	   payrollSystem.addEmployee(emp1);
	   payrollSystem.addEmployee(emp2);
	   System.out.println("Initial employee details:");
	   payrollSystem.displayEmp();
	   System.out.println("Removing employee");
	   payrollSystem.removeEmployee(2);
	   System.out.println("Remaining Employee Details:");
	   payrollSystem.displayEmp();
   }
}
















