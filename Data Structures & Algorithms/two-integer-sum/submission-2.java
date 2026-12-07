class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> twoSum = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (!twoSum.containsKey(target - nums[i])) {
                twoSum.put(nums[i], i);
            }
            else {
                return new int[] {twoSum.get(target - nums[i]), i};
            }
        }
        return new int[] {};
    }
}
