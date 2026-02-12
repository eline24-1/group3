package Group3;

public class Product {
	
	    private String name;
	    private double[] prices;

	    public Product(String name, double[] prices) {
	        this.name = name;
	        this.prices = prices;
	    }

	    // Method to calculate total price
	    public double calculateTotal() {
	        double total = 0;
	        for (double price : prices) {
	            total += price;
	        }
	        return total;
	    }

	    // Method to calculate discounted price (e.g., 10% off)
	    public double calculateDiscountedPrice(double discountPercentage) {
	        double total = calculateTotal();
	        double discountAmount = total * (discountPercentage / 100);
	        return total - discountAmount;
	    }

	    public void displayReceipt() {
	        double total = calculateTotal();
	        double discounted = calculateDiscountedPrice(10); // Applying 10% discount

	        System.out.println("Product: " + name);
	        System.out.println("Total Price: $" + total);
	        System.out.println("Price after 10% discount: $" + discounted);
	    }

	    // The "Engine" to run the code
	    public static void main(String[] args) {
	        double[] itemPrices = {19.99, 5.50, 12.00, 45.00};
	        Product myProduct = new Product("Monthly Supplies", itemPrices);
	        myProduct.displayReceipt();
	    }
	}


