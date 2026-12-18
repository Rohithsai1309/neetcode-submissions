class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int max=0;
        for(int i:weights)max+=i;
        int st=1,end=max,least=0;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(valid(mid,weights,days)){
                least=mid;
                end=mid-1;
            }
            else{
                st=mid+1;
            }
        }
    return least;
    }
    public boolean valid(int k,int[] weights,int d){
        int curr=0,days=0;
        for(int i:weights){
            if(i>k)return false;
            curr+=i;
            if(curr>k){
                days++;
                curr=i;
            }
        }
        if(curr>0)days++;
        return days<=d;
    }
}