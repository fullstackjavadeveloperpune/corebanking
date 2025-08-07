package com.vu.bank;

import java.util.Scanner;

public class CoreBankApplication {

	public static void main(String[] args) {

		long custAccountNumber = 12345;
		String custPassword = "VU";

		Scanner scanner = new Scanner(System.in);

		boolean flag = false;

		do {

			System.out.println("\n Please enter acc number & pwd: ");

			long accNumber = scanner.nextLong();

			String pwd = scanner.next();

			if (custAccountNumber == accNumber && custPassword.equals(pwd)) {
				System.out.println("WELCOME TO INDIA BANK");
				flag = false;
				break;
			} else {
				System.out.println("Invalid Credentials");
				flag = true;
			}
		} while (flag);

		double custAccountBalance = 10000;
		int amount;
		do {
			System.out.println("\n Please enter your choice: \n 1. Deposit \n 2. Withdraw \n 3. Transfer \n 4. Logout");

			int ch = scanner.nextInt();
			int otp, generatedOTP;

			

			switch (ch) {

			case 1:// Deposit

				System.out.println("\n Before Deposit Cust Acc Bal: " + custAccountBalance);

				System.out.println("\n Please enter amount for Deposit: ");

				amount = scanner.nextInt();

				custAccountBalance += amount;

				System.out.println("\n After Deposit Cust Acc Bal: " + custAccountBalance);

				break;

			case 2:// Withdraw

				System.out.println("\n Before withdraw Cust Acc Bal: " + custAccountBalance);

				System.out.println("\n Please enter amount for withdraw: ");

				amount = scanner.nextInt();

				if (custAccountBalance < amount) {
					System.out.println("Insufficient Funds");
				} else {
					custAccountBalance -= amount;

					System.out.println("\n Amount Withdraw Successfully");

					System.out.println("\n Remaining Acc Balance: " + custAccountBalance);
				}

				break;

			case 3:// Transfer

				System.out.println("\n Before Transfer Cust Acc Bal: " + custAccountBalance);

				System.out.println("\n Please enter amount for Transfer: ");

				amount = scanner.nextInt();

				if (custAccountBalance < amount) {
					System.out.println("Insufficient Funds");
				} else {

					otp = getOTP();

					System.out.println("\n Please enter OTP: " + otp);

					generatedOTP = scanner.nextInt();

					if (otp == generatedOTP) {

						custAccountBalance -= amount;

						System.out.println("\n Amount Transfer Successfully");

						System.out.println("\n After Transfer Cust Acc Bal: " + custAccountBalance);

					} else {
						System.out.println("Invalid OTP");
					}

				}

				break;

			case 4:// Logout

				System.out.println("Logout Successfully");
				System.exit(0);

				break;

			default:
				System.out.println("Invalid Choice");
				break;
			}
		} while (true);
	}

	static int getOTP() {
		return (int) (Math.random() * 9000 + 1000);
	}

}
