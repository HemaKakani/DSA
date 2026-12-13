package com.twopointers;

//In a sorted array to find a pair we use Two Pointers way of solving.
//Sorted array + Need a pair = Two Pointers

public class TwoSumII {

	public static void main(String[] args) {

		int[] a = { 10, 25, 40, 55, 60, 85 };

//		int n = a.length;
		int target = 100;
		int l = 0, r = a.length - 1;
		while (l < r) {
			int sum = a[l] + a[r];
			if (sum == target) {
				System.out.println("Target pair is : " + a[l] + "+" + a[r] + "=" + sum);
				break;
			} else if (sum < target)
				l++;
			else
				r--;
		}
	}
}
