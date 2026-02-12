package Group3;

public class Result {

	
	    private int[] scores; // Array to store scores

	    public Result(int[] scores) {
	        if (scores == null || scores.length == 0) {
	            throw new IllegalArgumentException("Scores array cannot be null or empty.");
	        }
	        this.scores = scores;
	    }

	    public int getHighestScore() {
	        int max = scores[0];
	        for (int i = 1; i < scores.length; i++) {
	            if (scores[i] > max) {
	                max = scores[i];
	            }
	        }
	        return max;
	    }

	    public int getLowestScore() {
	        int min = scores[0];
	        for (int i = 1; i < scores.length; i++) {
	            if (scores[i] < min) {
	                min = scores[i];
	            }
	        }
	        return min;
	    }

	    // Method to calculate average score
	    public double getAverageScore() {
	        int sum = 0;
	        for (int score : scores) {
	            sum += score;
	        }
	        return (double) sum / scores.length;
	    }

	    // Main method for testing
	    public static void main(String[] args) {
	        int[] examScores = {85, 92, 78, 90, 88};
	        Result result = new Result(examScores);

	        System.out.println("Highest Score: " + result.getHighestScore());
	        System.out.println("Lowest Score: " + result.getLowestScore());
	        System.out.println("Average Score: " + result.getAverageScore());
	    }
	}

