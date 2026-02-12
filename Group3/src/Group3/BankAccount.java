package Group3;

public class BankAccount {
	
	    private double[] transactions; // Array to store transactions

	    public BankAccount(double[] transactions) {
	        if (transactions == null || transactions.length == 0) {
	            throw new IllegalArgumentException("Transactions array cannot be null or empty.");
	        }
	        this.transactions = transactions;
	    }

	    public double getBalance() {
	        double balance = 0;
	        for (double t : transactions) {
	            balance += t;
	        }
	        return balance;
	    }

	    public double getTotalDeposits() {
	        double deposits = 0;
	        for (double t : transactions) {
	            if (t > 0) {
	                deposits += t;
	            }
	        }
	        return deposits;
	    }

	    // Method to calculate total withdrawals (negative transactions)
	    public double getTotalWithdrawals() {
	        double withdrawals = 0;
	        for (double t : transactions) {
	            if (t < 0) {
	                withdrawals += t;
	            }
	        }
	        return Math.abs(withdrawals); // return as positive value
	    }

	    // Main method for testing
	    public static void main(String[] args) {
	        double[] accountTransactions = {500.0, -200.0, 300.0, -150.0, -50.0};
	        BankAccount account = new BankAccount(accountTransactions);

	        System.out.println("Balance: " + account.getBalance());
	        System.out.println("Total Deposits: " + account.getTotalDeposits());
	        System.out.println("Total Withdrawals: " + account.getTotalWithdrawals());
	    }
	}

