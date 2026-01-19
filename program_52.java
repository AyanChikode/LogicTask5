package com.LogicTask5;
import java.util.Scanner;
public class program_52 {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of Array :");
		int n = sc.nextInt();
		int num[] = new int[n];
		for(int i = 0; i < n ; i ++) {
			num[i] = sc.nextInt();
		}
		int sum = 0 ;
		for(int i = 0; i <num.length ; i++ ) {
			sum += num[i];
		}
		double avg = (double) sum / n;
		System.out.println("Average is ="+avg);
		System.out.println("Sum is = "+sum);
	}
}
