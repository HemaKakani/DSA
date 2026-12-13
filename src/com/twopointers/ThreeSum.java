package com.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

	private static List<List<Integer>> ans = new ArrayList<>();

	public static void main(String[] args) {

		int[] nums = { -1, 0, 1, 2, -1, -4 };

		Arrays.sort(nums);
		int n = nums.length;
		for (int i = 0; i < n - 2; i++) {
			if (i > 0 && nums[i] == nums[i - 1])
				continue;
			int l = i + 1, r = n - 1;
			while (l < r) {
				int total = nums[i] + nums[l] + nums[r];
				if (total == 0) {
					ans.add(List.of(nums[i], nums[l], nums[r]));
					l++;
					r--;
					while (l < r && nums[l] == nums[l - 1]) {
						l++;
					}

				} else if (total < 0)
					l++;
				else
					r--;
			}
		}
		System.out.println("The groups which give the total as 0 are : " + ans);
	}
}
