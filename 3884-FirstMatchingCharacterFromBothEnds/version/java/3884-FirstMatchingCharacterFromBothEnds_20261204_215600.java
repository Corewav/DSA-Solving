// Last updated: 12/4/2026, 9:56:00 PM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        int n  = s.length();
4        int i = 0;
5        int j = n-1;
6        
7        while(i<=j) {
8            if(s.charAt(i) == s.charAt(j)) {
9                return i;
10            }
11            i++;
12            j--;
13        }
14
15        return -1;
16    }
17}