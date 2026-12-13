class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(i%2!=0){
                char l=shift(arr[i-1],arr[i]);
                arr[i]=l;
            }
        }
        return new String(arr);
    }
    public char shift(char a,char b){
        int n=b-'0';
        char x=(char)(a+n);
        return x;
    }
}