class Solution {
    public int splitArray(int[] nums, int k) {
        int max=nums[0],sum=0;
        for(int i: nums){
            max=Math.max(max,i);
            sum+=i;
        }
        // int st=max,end=sum,finMax=rec(st,end,k,nums);
        int st=max,end=sum,finMax=0;
        while(st<=end){
            int mid=st+(end-st)/2;
            int curr=helper(k,nums,mid);
            if(curr==-1){
                st=mid+1;
            }
            else{
                finMax=curr;
                end=mid-1;
            }
        }
        return finMax;
    }
    // public int rec(int st,int end,int k,int[] nums){
    //     int ans=Integer.MAX_VALUE;
    //     while(st<=end){
    //         int mid=st+(end-st)/2;
    //         int curr=helper(k,nums,mid);
    //         if(curr==-1){
    //             ans=Math.min(rec(mid+1,end,k,nums),rec(st,mid-1,k,nums));
    //         }
    //         return curr;
    //     }
    //     return Integer.MAX_VALUE;
    // }
    public int helper(int k,int[] nums,int sumN){
        int currK=1;
        int len=0;
        int currSum=0;
        int currMax=0;
        while(len<nums.length){
            if(currSum+nums[len]>sumN){
                currMax=Math.max(currMax,currSum);
                currSum=0;
                currK++;
            }
            currSum+=nums[len++];
        }
        currMax=Math.max(currMax,currSum);
        if(currK>k)return -1;
        return currMax;
    }

}