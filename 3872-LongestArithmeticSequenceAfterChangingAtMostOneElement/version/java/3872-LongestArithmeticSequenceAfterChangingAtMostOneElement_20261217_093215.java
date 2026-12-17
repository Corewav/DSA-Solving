// Last updated: 12/17/2026, 9:32:15 AM
1import java.util.*;
2class Solution {
3    public int longestArithmetic(int[] nums) {
4        int n = nums.length;
5        int[] prefix = new int[n];
6        int[] suffix = new int[n];
7        int diff = nums[1] - nums[0];
8        int count = 1;
9        prefix[0] = 1;
10        for(int i=1;i<n;i++){
11            if(nums[i]-nums[i-1]==diff){
12                count++;
13            } else{
14                diff=nums[i]-nums[i-1];
15                count=2;
16            }
17            prefix[i]=count;
18        }
19        diff=nums[n-1]-nums[n-2];
20        count=1;
21        suffix[n-1]=1;
22        for(int i=n-2;i>=0;i--){
23            if(nums[i+1]-nums[i]==diff){
24                count++;
25            } else{
26                diff=nums[i+1]-nums[i];
27                count=2;
28            }
29            suffix[i]=count;
30        }
31        int ans=0;
32        ans=Math.max(suffix[1]+1,prefix[n-2]+1);
33        for(int i=1;i<n-1;i++){
34            int length=Math.max(prefix[i-1],suffix[i+1])+1;
35            ans=Math.max(ans,length);
36            if((nums[i+1]-nums[i-1])%2==0){
37                int d=(nums[i+1]-nums[i-1])/2;
38                int left=1;
39                if(i>=2 && nums[i-1]-nums[i-2]==d){
40                    left=prefix[i-1];
41                }
42                int right=1;
43                if(i<=n-3 && nums[i+2]-nums[i+1]==d){
44                    right=suffix[i+1];
45                }
46                ans=Math.max(ans,left+right+1);
47            }
48        }
49        return ans;
50    }
51}