package com.learn.array;

import java.util.Arrays;

public class Array01 {

    public static void main(String[] args) {
        Array01 array = new Array01();

        int[] twoSumRes = array.twoSum(new int[]{3, 2, 3}, 6);
        System.out.println(Arrays.toString(twoSumRes));

        int[] twoSumForSortedArrayRes = array.twoSumForSortedArray(new int[]{2, 6, 14, 18, 20, 26, 40, 50}, 38);
        System.out.println(Arrays.toString(twoSumForSortedArrayRes));

        String prefix = array.longestCommonPrefix(new String[]{"flower", "flow", "flight"});
        System.out.println(prefix);

        int[] duplicateArr = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int uniqueNums = array.removeDuplicates(duplicateArr);
        System.out.println(uniqueNums);
        System.out.println(Arrays.toString(duplicateArr));

        int[] removalArray = new int[] {0,1,2,2,3,0,4,2};
        int remainingCount = array.removeElement(removalArray, 2);
        System.out.println(remainingCount);
        System.out.println(Arrays.toString(removalArray));
    }

    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if ((nums[i] + nums[j]) == target) {
                    result[0] = i;
                    result[1] = j;
                    break;
                }
            }
        }

        return result;
    }

    // Optimized for sorted array
    public int[] twoSumForSortedArray(int[] nums, int target) {
        int[] result = new int[2];

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];

            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return result;
    }

    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }

    public int removeDuplicates(int[] nums) {

        int index = 0;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[index]) {
                index++;
                nums[index] = nums[j];
            }
        }

        return index + 1;
    }

    // 0,1,2,2,3,0,4,2  -- 2
    // 0,1,3,0,4,
    public int removeElement(int[] nums, int val) {
        int index = 0;

        for (int j = 0; j < nums.length;j++) {
            if (nums[j] != val) {
                nums[index] = nums[j];
                index++;
            }
        }

        return index;
    }
}
