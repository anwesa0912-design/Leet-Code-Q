class Solution {
    public String shortestPalindrome(String s) {
     long f=0,r=0,p=1;
     long b=31,mod=1000000007;
     int bestEnd=-1;
     for(int i=0;i<s.length();i++){
        int v=s.charAt(i)-'a'+1;
        f=(f*b+v)%mod;
        r=(r+v*p)%mod;
        p=(p*b)%mod;
        if(f==r){
            bestEnd=i;
        }
     }   
     String suf=s.substring(bestEnd+1);
     String pre=new StringBuilder(suf).reverse().toString();
     return pre+s;
    }
}