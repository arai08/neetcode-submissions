class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        seen = set()

        for num in nums: #O(n) time 
            if num not in seen:
                seen.add(num) #O(n) space
                continue
            else:
                return True

        return False