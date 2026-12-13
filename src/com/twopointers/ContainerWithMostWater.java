package com.twopointers;

public class ContainerWithMostWater {

	public static int main(String[] args) {

		int[] conHeights = { 2, 7, 4, 3, 8, 5 };

		int n = conHeights.length;
		int l = 0, r = n - 1, max = 0;
		while (l < r) {
			int area = Math.min(conHeights[l], conHeights[r]) * (r - l);
			max = Math.max(max, area);
			if (conHeights[l] < conHeights[r]) {
				l++;
			} else
				r--;
		}
		return max;
	}

}
