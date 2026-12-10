import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();

        // Record the initial index of every distinct element in nums
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        // Apply each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valueToIndex.get(oldVal);
            nums[idx] = newVal;

            // Update map: oldVal is no longer in nums, newVal is now at idx
            valueToIndex.remove(oldVal);
            valueToIndex.put(newVal, idx);
        }

        return nums;
    }
}