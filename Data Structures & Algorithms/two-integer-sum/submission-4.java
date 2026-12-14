class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> complements = new HashMap<>();
        int[] twoSum = new int[2];

        for (int i = 0; i < nums.length; i++){
            if (complements.containsKey(target - nums[i])) {
                twoSum[0] = complements.get(target - nums[i]);
                twoSum[1] = i;
                return twoSum;
            }
            else {
                complements.put(nums[i], i);
            }
        }
        return twoSum;
    }
}
