class Solution(object):
    def toggleLightBulbs(self, bulbs):
        """
        :type bulbs: List[int]
        :rtype: List[int]
        """
        ans=[]
        all_bulbs=[0]*101
        for i in bulbs:
            all_bulbs[i]^=1
        
        for bulb in range(101):
            if all_bulbs[bulb]==1:
                ans.append(bulb)
        return ans


# My approach is to use a boolean lookup table which shows the state of the switch 
# As there are always 100 bubls it wont cause memory issues
# Initiallly all bublbs will be 0 indicating off
# Traverse in the given array and toggle the bulb[i]th switch in lookup table
# To make the bulb toggle i have used XOR operation
# Finally traverse the lookup table and keep appending the bulb which is on
