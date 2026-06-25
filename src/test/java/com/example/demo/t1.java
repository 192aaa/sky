package com.example.demo;

import java.util.HashMap;

class t1 {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            // 找到匹配数字，直接返回下标数组
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            // 存入当前数字和下标
            map.put(nums[i], i);
        }
        // 题目保证必有唯一解，此处不会执行
        return new int[]{};
    }
}
