package com.LogicTask5;
import java.util.Scanner;
public class Program_51 {
	public static void main ( String args []) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of array :");
		int n = sc.nextInt();
		int[] num = new int [n];
		System.out.println("Enter the element of array :");
		for (int i = 0; i < n ; i++) {
			num[i] = sc.nextInt();
		}
		int max = num[0];
		int min = num[0];
		
		for(int i = 1 ; i < n ; i ++) {
			if(num[i] > max) {
				max = num[i];
			}
			if(num [i] < min) {
				min = num[i];
			}
		}
		System.out.println("Maximum Element is ="+max);
		System.out.println("Minimum Element is ="+min);
	}

}
