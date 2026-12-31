class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n= gas.length;
        int sum=0, start=0;
        int total=0;

        for(int i=0; i<n; i++)
        {
            sum+= gas[i]-cost[i];
            total+= gas[i]-cost[i];
            if(sum<=0 && i!=n-1)
            {
                start=i+1;
                sum=0;
            }
        }
        if(total<0)
            return -1;
        return start;
    }
}