// Last updated: 12/16/2026, 5:23:27 PM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int ans = 0, n = nums.length;
4        int prefix[] = new int[n];
5        int suffix[] = new int[n];
6        prefix[0] = 1;
7        for(int i=1; i<n; i++) {
8            if(nums[i] >= nums[i-1]) prefix[i] = prefix[i-1]+1;
9            else prefix[i] = 1;
10        }
11        suffix[n-1] = 1;
12        for(int i=n-2; i>=0; i--) {
13            if(nums[i] <= nums[i+1]) suffix[i] = suffix[i+1]+1;
14            else suffix[i] = 1;
15        }
16        for(int i=0; i<n; i++) {
17            ans = Math.max(ans, Math.max(prefix[i], suffix[i]));
18        }
19        for(int i=0; i<n-1; i++) {
20            ans = Math.max(ans, prefix[i]+1);
21        }
22        for(int i=n-1; i>0; i--) {
23            ans = Math.max(ans, suffix[i]+1);
24        }
25        for(int i=1; i<n-1; i++) {
26            if(nums[i+1] >= nums[i-1]) {
27                ans = Math.max(ans, prefix[i-1]+suffix[i+1]+1);
28            }
29        }
30        return ans;
31    }
32}