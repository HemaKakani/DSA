package com.twopointers;

import java.util.Scanner;

public class TwoSumEx2 {

	public static void main(String[] args) {

		int[] a = { 2, 4, 5, 8, 11 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the target :");
		int target = sc.nextInt();

		int l = 0, r = a.length - 1;
		while (l < r) {
			int sum = a[l] + a[r];
			if (sum == target) {
				System.out.println("The desired target pair is:" + a[l] + "+" + a[r] + "=" + sum);
				break;
			} else if (sum < target)
				l++;
			else
				r--;
		}

	}

}
