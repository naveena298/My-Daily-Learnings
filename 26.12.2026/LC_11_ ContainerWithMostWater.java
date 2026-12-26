class Solution {
    //user defined function for finding min value
    public static int min(int a,int b)
    {
        if (a>b){
            return b;
        }
        else{
            return a;
        }
    }
   //user defined function for finding max value
    public static int max(int a,int b)
    {
        if (a<b){
            return b;
        }
        else{
            return a;
        }
    }

    public int maxArea(int[] height) {
        int left;
        int right;
        int max;
        int smaller;
        int noe;
        int area;
        noe= height.length;
        left=0;
        right=noe-1;
        max=0;
        while (left<right)
        {
           smaller=min(height[left],height[right]);
           area=smaller*(right-left);
           max=max(area,max);

           if (height[left]<height[right]){
            left++;
           }
           else if(height[left]>height[right]){
            right--;
           }
           else{
            left++;
            right--;
           }
        }
        return max;
    }
    
}

/*
My approach is to use 2pointers i.e. left and right starts from 0 and len-1
At each step find the smallest side which is used to find the area
Them calculate area and update max if area >max
Then move the pointer whose value is smaller
If both hold same value move both of them

LOOP till left=right
*/
// I have used java to code this and also defined functions to calucalte min and max which is more efficient than built-in functions
