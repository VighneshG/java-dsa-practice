package TwoSum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
* Given an array of integers nums and an integer target, return the indices i and j
* such that nums[i] + nums[j] == target and i != j.
* You may assume that every input has exactly one pair of indices i and j that satisfy the condition.
* Return the answer with the smaller index first.
*/
public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {3,5,7,10};
        int target = 10;

        int[] ans = twoSum(nums, target);
        System.out.println(Arrays.toString(ans));
    }

    private static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){

            if(map.containsKey(target-nums[i])){
                return new int[] {map.get(target-nums[i]), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {0,0};
    }
}
