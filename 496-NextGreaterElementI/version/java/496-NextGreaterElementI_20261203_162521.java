// Last updated: 12/3/2026, 4:25:21 PM
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        int nextGreter ;
4        boolean match ;
5        for(int i = 0 ; i < nums1.length ; i ++){
6            match = false ;
7            nextGreter = -1 ;
8            for(int j = 0 ; j < nums2.length ; j++){
9                if(nums2[j] == nums1[i]){
10                    match = true ;
11                }
12                if(match && nums2[j] > nums1[i])
13                {
14                    if(nextGreter == -1){
15                        nextGreter = nums2[j];
16                    }
17                }
18            }
19            nums1[i] = nextGreter;
20        }
21        return nums1 ;
22    }
23}