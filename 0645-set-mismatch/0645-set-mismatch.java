class Solution {
    public int[] findErrorNums(int[] nums) {
        
        int []r=new int[2];
       Arrays.sort(nums);
       int d,e,s,m;
       e=0;s=0;d=0;
       int n=nums.length;
       for(int i=0;i<n;i++){
        e+=nums[i];
        if(i+1<n&&nums[i]==nums[i+1]) d=nums[i];
       }
       s=(n*(n+1))/2;
        m=s-(e-d);
        r[0]=d;
        r[1]=m;
        return r;
    }
}