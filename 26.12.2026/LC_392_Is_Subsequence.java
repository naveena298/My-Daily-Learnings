//Java
class Solution {
    public boolean isSubsequence(String s, String t) {
        int noe_s;
        int noe_t;
        noe_s=s.length();
        noe_t=t.length();
        int i;
        int j;

        i=0;
        j=0;

        while((i<noe_s) && (j<noe_t))
        {
            if (s.charAt(i)==t.charAt(j)){
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        if (i==noe_s){
            return true;
        }
        else{
            return false;
        }
    }

  /*

  Check if len(s)<len(t) ,if not immediately return false
  Then declare two variables which starts from 0
  One for to iterate over s and another to iterate over t
  If both the characters match increment both . else increment j alone
  LOOP till i<len(s) and j<len(t)

  if i moved beyond the range of s conclude that every element is present in t and return true
  else return false
  */
}
