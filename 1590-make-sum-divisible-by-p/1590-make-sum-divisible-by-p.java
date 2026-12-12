import java.util.*;

class Solution {
    public int minSubarray(int[] nums, int p) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        int target = (int)(totalSum % p);
        if (target == 0) {
            return 0; // Already divisible by p
        }

        // Stores: (prefix sum remainder -> latest index seen)
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int currRem = 0;
        int minLen = nums.length;

        for (int i = 0; i < nums.length; i++) {
            currRem = (currRem + nums[i]) % p;
            int neededRem = (currRem - target + p) % p;

            if (map.containsKey(neededRem)) {
                minLen = Math.min(minLen, i - map.get(neededRem));
            }

            map.put(currRem, i);
        }

        // Cannot remove the entire array
        return minLen < nums.length ? minLen : -1;
    }
}