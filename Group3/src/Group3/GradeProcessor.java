package Group3;

public class GradeProcessor {

	
	    private int[] marks; // Array to store marks

	    public GradeProcessor(int[] marks) {
	        if (marks == null || marks.length == 0) {
	            throw new IllegalArgumentException("Marks array cannot be null or empty.");
	        }
	        this.marks = marks;
	    }

	    public double getAverage() {
	        int sum = 0;
	        for (int mark : marks) {
	            sum += mark;
	        }
	        return (double) sum / marks.length;
	    }

	    public int countPasses() {
	        int count = 0;
	        for (int mark : marks) {
	            if (mark >= 40) {
	                count++;
	            }
	        }
	        return count;
	    }

	    // Method to count failures (marks < 40)
	    public int countFailures() {
	        int count = 0;
	        for (int mark : marks) {
	            if (mark < 40) {
	                count++;
	            }
	        }
	        return count;
	    }

	    // Main method for testing
	    public static void main(String[] args) {
	        int[] studentMarks = {35, 60, 45, 80, 25, 90, 55};
	        GradeProcessor processor = new GradeProcessor(studentMarks);

	        System.out.println("Average Marks: " + processor.getAverage());
	        System.out.println("Pass Count: " + processor.countPasses());
	        System.out.println("Fail Count: " + processor.countFailures());
	    }
	}

