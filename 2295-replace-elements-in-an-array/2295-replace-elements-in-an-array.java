class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int []pos=new int[1000001];
        for(int i=0;i<nums.length;i++){
            int c=nums[i];
            pos[c]=i;
        }
        for(int i=0;i<operations.length;i++){
            int idx=pos[operations[i][0]];
            nums[idx]=operations[i][1];
            pos[operations[i][1]]=idx;
        }
            return nums;
        }
    }
