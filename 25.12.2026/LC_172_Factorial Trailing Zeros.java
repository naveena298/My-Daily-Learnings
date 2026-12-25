class Solution {
    public int trailingZeroes(int n) {
        // the no of trailing zeros in the n! is the no of (2*5) or no of 5's in the number
        // bccoz there a abundant no of even nos in the range 1 to n
        // so just counting the no of 5's is enough to determine the no of trailing zeros
        // continously divide the num by 5 and add the quotient to the cnt
        int copy;
        int cnt;
        copy=n; //taking a copy of the given number
        cnt=0;  //initializing the count with 0
        while (copy>=5) 
        {
            cnt+=copy/5;
            copy/=5;
        }
        return cnt;
    }
}
