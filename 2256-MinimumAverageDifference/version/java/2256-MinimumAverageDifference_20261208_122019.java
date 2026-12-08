// Last updated: 12/8/2026, 12:20:19 PM
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        long c=0;
4        for(int i=nums.length-1;i>=0;i--) {
5            c+=nums[i];
6        }
7        long ls=0;
8        int ind=0;
9        long res=Long.MAX_VALUE;
10        for(int i=0;i<nums.length;i++) {
11            c-=nums[i];
12            ls+=nums[i];
13            long y=nums.length-i-1;
14            if(y==0) y=1;
15            long t=Math.abs((ls/(i+1))-(c/y));
16            if(t<res) {
17                ind=i;
18                res=t;
19            }
20        }
21        return ind;
22
23    }
24}
25