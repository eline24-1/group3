package Group3;

public class Student2 {
	
	
	    String name;
	    int[] marks;

	    public Student2(String name, int[] marks) {
	        this.name = name;
	        this.marks = marks;
	    }

	    public double getAverage() {
	        int sum = 0;
	        for (int m : marks) sum += m;
	        return (double) sum / marks.length;
	    }

	    // Move the main method here!
	    public static void main(String[] args) {
	        Student2 s1 = new Student2("John", new int[]{80, 75, 90});
	        Student2 s2 = new Student2("Sarah", new int[]{95, 98, 92});
	        
	        Student2[] studentsList = {s1, s2};
	        
	        ClassRoom room = new ClassRoom(studentsList);
	        room.displayClassStats();
	    }
	}

	class ClassRoom {
	    private Student2[] students;

	    public ClassRoom(Student2[] students) {
	        this.students = students;
	    }

	    public void displayClassStats() {
	        double totalClassSum = 0;
	        for (Student2 s : students) {
	            totalClassSum += s.getAverage();
	        }
	        System.out.println("Class Average: " + (totalClassSum / students.length));
	    }
	}


