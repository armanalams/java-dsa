class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        int n=s1.length();
        char[]a1=s1.toCharArray();
         
        char[]a2=s2.toCharArray();

        Arrays.sort(a1);
         Arrays.sort(a2);



         boolean s1break=true;
         boolean s2break=true;

         for(int i=0; i<n; i++){
            if(a1[i]<a2[i]) s1break=false;
            if(a1[i]>a2[i]) s2break=false;
         }

         return s1break || s2break;
        
    }
}
