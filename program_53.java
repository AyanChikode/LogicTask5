package com.LogicTask5;
import java.util.Scanner;
public class program_53 {
	public static void main (String [] args ) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of Array :");
		int n = sc.nextInt();
	
		int [] num = new int [n];
		int [] rev = new int [n];
		System.out.println("Enter the element of array :");
		for(int i = 0; i < n ; i++) {
			num [i] = sc.nextInt();
		}
		for(int i = 0; i < n; i++) {
			rev[i] = num[n - 1 - i];
		}
		System.out.println("Reversed Array:");
		for(int i = 0; i < n ; i++) {
			System.out.println(rev[i] + "");
		}
	}
}
