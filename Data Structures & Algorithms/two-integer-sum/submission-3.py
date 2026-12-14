class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        complements = {}

        for i in range(len(nums)):
            if target - nums[i] in complements:
                return [complements[target - nums[i]], i]
            else:
                complements[nums[i]] = i