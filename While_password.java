package com.index;

import java.util.Scanner;

public class While_password {

	public static void main(String[] args) {
		System.out.println("Enter Your Password");
		Scanner sc=new Scanner(System.in);
		String password=sc.nextLine();
		while(password.length()<8) {
			System.out.println("Password Too Short");
			System.out.println("Enter your password");
			password=sc.nextLine();
		}
		System.out.println("Password assigned successfully!");
		sc.close();
	}
}
