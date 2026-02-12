package Group3;

public class Employee {
	
	
	    String name;
	    double[] monthlySalaries;

	    Employee(String name, double[] monthlySalaries) {
	        this.name = name;
	        this.monthlySalaries = monthlySalaries;
	    }
	    double calculateTotalSalary() {
	        double total = 0;
	        for (double salary : monthlySalaries) {
	            total += salary; 
	        }
	        return total;
	    }

	    double calculateAverageSalary() {
	        return calculateTotalSalary() / monthlySalaries.length;
	    }
	    void displaySalaryInfo() {
	        System.out.println("Employee Name: " + name);
	        System.out.println("Total Salary: " + calculateTotalSalary());
	        System.out.println("Average Salary: " + calculateAverageSalary());
	    }
	    public static void main(String[] args) {
	        double[] salaries = {500.0, 520.5, 510.0, 530.0};

	        Employee emp = new Employee("Alice", salaries);
	        emp.displaySalaryInfo();
	    }
	}


