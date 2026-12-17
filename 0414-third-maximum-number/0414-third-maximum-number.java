class Solution {
    public int thirdMax(int[] nums) {
        Long p=null,q=null,r=null;
        for(int i=0;i<nums.length;i++){
         long x=nums[i];
         if ((p!=null&& x==p)||(q!=null&&x==q)||(r!=null&& x==r)) continue;
         if(p==null||x>p){
            r=q;
            q=p;
            p=x;
         } 
         else if(q==null||x>q){
            r=q;
            q=x;
         }
         else if(r==null||x>r) r=x;
        }
        return r==null?p.intValue():r.intValue();
    }
}