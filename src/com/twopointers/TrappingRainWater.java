package com.twopointers;

public class TrappingRainWater {

	public static void main(String[] args) {

		int[] building = { 3, 0, 2, 5, 1, 4 };

		int n = building.length;
		int l = 0, r = n - 1, waterLevel = 0;
		int leftMax=0, rightMax=0;
		while (l < r) {
			if (building[l] < building[r]) {
				leftMax = Math.max(leftMax, building[l]);
				waterLevel += leftMax - building[l];
				l++;
			} else { 
				rightMax = Math.max(rightMax, building[r]);
				waterLevel += rightMax - building[r];
				r--;
			}
		}
//		return waterLevel;
		System.out.println("The most trapped rain water : " + waterLevel);
	}

}
