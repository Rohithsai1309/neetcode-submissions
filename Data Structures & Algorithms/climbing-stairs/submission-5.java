class Solution {
    int[] memory;
    public int helper(int n){
        if(n<0)return 0;
        if(n==0) {memory[n]=1;return 1;};
        if(memory[n]!=-1)return memory[n];
        memory[n] = helper(n-2) + helper(n-1);
        return helper(n-2) + helper(n-1);
        
    }
    public int climbStairs(int n) {
        memory=new int[n+1];
        for(int i=0;i<=n;i++){
            memory[i]=-1;
        }
        return helper(n);
    }
}
