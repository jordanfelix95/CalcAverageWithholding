package calcAverageWithholding;

import java.util.Scanner;

public class TaxWithheld {

	public static void main(String[] args) {
		
		Scanner scnr = new Scanner(System.in);
		double taxRate = 0.0;
		double taxWithheld = 0.0;
		int income = 0;
		
		//Capture the user's input and assign it to our income variable.
		System.out.println("Please enter your weekly average income, rounded to the nearest whole dollar: ");
		income = scnr.nextInt();
		
		//If block to determine the taxRate, based off of their income level. 
		if (income > 0 && income < 500) {
			taxRate = 0.10;
		}
		else if (income >= 500 && income < 1500 ) {
			taxRate = 0.15;
		}
		else if (income >= 1500 && income < 2500) {
			taxRate = 0.20;
		}
		else if (income >= 2500) {
			taxRate = 0.30;
		}
		else {
			taxRate = -1.0;	//Set the rate to -1 if they enter an invalid value.
		}
		
		
		if (taxRate != -1.0) {	//As long as they provide a valid income value, calculate total taxes withheld and print out the results.
			taxWithheld = income * taxRate;
			System.out.print("With an income of " + income + ", your tax rate is ");
			System.out.printf("%.2f", taxRate); 
			System.out.print("%.\nYour total withholdings per pay period is ");
			System.out.printf("%.2f.", taxWithheld);
		}
		else {		
			System.out.println("Invalid entry detected.\nPlease try again.");	//Otherwise, alert the user to the error and for them to try again.
		}
	}	
}