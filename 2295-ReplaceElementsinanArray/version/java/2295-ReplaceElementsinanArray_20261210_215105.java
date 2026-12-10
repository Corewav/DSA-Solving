// Last updated: 12/10/2026, 9:51:05 PM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        Map<Integer,Integer> map = new HashMap<>();
4        for (int i = 0; i < nums.length; i++){
5            map.put(nums[i], i);
6        }
7        for(int[] op : operations){
8            int oldVal = op[0];
9            int newVal = op[1];
10            int index = map.get(op[0]);
11            nums[index] = newVal; 
12            map.put(newVal, index); 
13            map.remove(oldVal);
14        }
15        return nums;
16    }
17}