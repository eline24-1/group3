package Group3;

public class TemperatureRecord {
	
	
	    private double[] temperatures; // Array to store temperatures for 7 days

	    public TemperatureRecord(double[] temperatures) {
	        if (temperatures.length != 7) {
	            throw new IllegalArgumentException("Temperature array must have exactly 7 elements.");
	        }
	        this.temperatures = temperatures;
	    }

	    public double getMaxTemperature() {
	        double max = temperatures[0];
	        for (int i = 1; i < temperatures.length; i++) {
	            if (temperatures[i] > max) {
	                max = temperatures[i];
	            }
	        }
	        return max;
	    }

	    public double getMinTemperature() {
	        double min = temperatures[0];
	        for (int i = 1; i < temperatures.length; i++) {
	            if (temperatures[i] < min) {
	                min = temperatures[i];
	            }
	        }
	        return min;
	    }

	    public double getAverageTemperature() {
	        double sum = 0;
	        for (double temp : temperatures) {
	            sum += temp;
	        }
	        return sum / temperatures.length;
	    }

	    // Main method for testing
	    public static void main(String[] args) {
	        double[] weekTemps = {30.5, 32.0, 28.7, 31.2, 29.8, 33.1, 30.0};
	        TemperatureRecord record = new TemperatureRecord(weekTemps);

	        System.out.println("Maximum Temperature: " + record.getMaxTemperature());
	        System.out.println("Minimum Temperature: " + record.getMinTemperature());
	        System.out.println("Average Temperature: " + record.getAverageTemperature());
	    }
	}


