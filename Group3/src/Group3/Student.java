package Group3;

public class Student {
	
	
	    String name;
	    int[] marks;
	    Student(String name, int[] marks) {
	        this.name = name;
	        this.marks = marks;
	    }
	    double calculateAverage() {
	        int sum = 0;
	        for (int mark : marks) {
	            sum += mark;   // arithmetic addition
	        }
	        return (double) sum / marks.length; // arithmetic division
	    }
	    void displayAverage() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Average Score: " + calculateAverage());
	    }
	    public static void main(String[] args) {
	        int[] marks = {80, 75, 90, 85, 70};

	        Student student = new Student("Ella", marks);
	        student.displayAverage();
	    }
	}

