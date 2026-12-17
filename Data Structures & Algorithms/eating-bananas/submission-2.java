class Solution {

    public int minEatingSpeed(int[] piles, int h) {
        int end=1,start=1;
        for(int i:piles){
            end=Math.max(end,i);
        }
        int last_worked=1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(canEat(mid,piles,h)){
                end=mid-1;
                last_worked=mid;
            }
            else{
                start=mid+1;
            }
        }
    return last_worked;
    }

    public boolean canEat(int k,int[] piles,int h){
        long counter=0;
        for(int i:piles){
            counter+=(long) Math.ceil((double)i/k);
            
        }
        return counter<=(long) h;
    }
}
