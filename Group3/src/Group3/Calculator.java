package Group3;

public class Calculator {
	
	
	    private int[] numbers; // Array to store numbers

	    public Calculator(int[] numbers) {
	        if (numbers == null || numbers.length == 0) {
	            throw new IllegalArgumentException("Numbers array cannot be null or empty.");
	        }
	        this.numbers = numbers;
	    }

	    public int getSum() {
	        int sum = 0;
	        for (int num : numbers) {
	            sum += num;
	        }
	        return sum;
	    }

	    public int getProduct() {
	        int product = 1;
	        for (int num : numbers) {
	            product *= num;
	        }
	        return product;
	    }

	    public double getMean() {
	        return (double) getSum() / numbers.length;
	    }

	    public static void main(String[] args) {
	        int[] values = {2, 4, 6, 8};
	        Calculator calc = new Calculator(values);

	        System.out.println("Sum: " + calc.getSum());
	        System.out.println("Product: " + calc.getProduct());
	        System.out.println("Mean: " + calc.getMean());
	    }
	}


