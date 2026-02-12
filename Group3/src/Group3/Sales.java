package Group3;

public class Sales {

	
	    private int[] dailySales; // Array to store daily sales

	    public Sales(int[] dailySales) {
	        if (dailySales == null || dailySales.length == 0) {
	            throw new IllegalArgumentException("Sales array cannot be null or empty.");
	        }
	        this.dailySales = dailySales;
	    }

	    public int getTotalSales() {
	        int total = 0;
	        for (int sale : dailySales) {
	            total += sale;
	        }
	        return total;
	    }

	    public double getAverageSales() {
	        return (double) getTotalSales() / dailySales.length;
	    }

	    public int getHighestSalesDay() {
	        int max = dailySales[0];
	        for (int i = 1; i < dailySales.length; i++) {
	            if (dailySales[i] > max) {
	                max = dailySales[i];
	            }
	        }
	        return max;
	    }

	    // Main method for testing
	    public static void main(String[] args) {
	        int[] weekSales = {120, 150, 90, 200, 175, 80, 220};
	        Sales sales = new Sales(weekSales);

	        System.out.println("Total Sales: " + sales.getTotalSales());
	        System.out.println("Average Sales: " + sales.getAverageSales());
	        System.out.println("Highest Sales Day: " + sales.getHighestSalesDay());
	    }
	}

