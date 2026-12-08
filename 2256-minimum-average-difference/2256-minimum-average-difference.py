class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        sum2 = sum(nums)
        l = 1
        r = len(nums) - 1
        avg = float('inf')
        ans = -1
        sum1 = 0
        for x in nums:
            sum2 -= x
            sum1 += x
            left_avg = sum1 // l
            if r > 0:
                right_avg = sum2 // r
            else:
                right_avg = 0
            curravg = abs(left_avg - right_avg)
            if curravg < avg:
                avg = curravg
                ans = l-1
            l += 1
            r -= 1
            if avg == 0:
                break
        return ans

