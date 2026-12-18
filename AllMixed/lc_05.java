class Solution {
    public String longestPalindrome(String s) {
        if(s.length()==1)return s;
        int st=0;
        int end=0;
        for(int i=0; i<s.length(); i++){
            int oddLength=(isPalindrome(s,i,i));
            int evenLength=(isPalindrome(s,i, i+1));

            int length=Math.max(oddLength,evenLength);
            if(length>end-st){
                st=i-(length-1)/2;
                end=i+length/2;
            }
        }
        return s.substring(st,end+1);
    }
    public int isPalindrome(String s, int left, int right){
     while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return right-left-1;
        }
    }
