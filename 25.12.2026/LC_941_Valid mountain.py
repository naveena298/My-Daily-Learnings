class Solution(object):
    def validMountainArray(self, arr):
        """
        :type arr: List[int]
        :rtype: bool
        """
        if len(arr)<3:
            return False
        
        #if the arr starts decresing return false
        if arr[0]>arr[1]:
            return False

        fff=False #flag to track if there is a peak
        for i in range(1,len(arr)): #traverse from 1 to n-1 and compare curr and prev element
            prev=arr[i-1]
            curr=arr[i]
            if prev==curr: #if both arr same immediately return false
                return False
            elif (not fff) and (prev<curr): #if flag is not set and the arr is in increasing order continue
                continue
            elif (not fff) and (prev>curr): #if flag is not set and the arr goes down set the flag
                fff=True
            elif fff and (prev<curr): #if the flag is set and the arr goes up return false,bcoz the mountain cannot go up after a peak
                return False

        return fff #if the arr is traverse and the mountaion goes up and dowm once return true


#I have solved it using only one traversal and correctly handling edge cases usinng the help of flag.
#this is the solution i have done in leetcode using python
