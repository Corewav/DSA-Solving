// Last updated: 12/7/2026, 12:14:51 AM
1class Solution {
2    public String resultingString(String s) {
3       
4        StringBuilder sb=new StringBuilder();
5        for(char ch:s.toCharArray()){
6            sb.append(ch);
7            while(sb.length()>1){
8                int i=sb.length();
9                char pre=sb.charAt(i-2);
10                char curr=sb.charAt(i-1);
11                int d=Math.abs(curr-pre);
12                if(d==1||d==25){
13                    sb.delete(i-2,i);
14                }
15                else{
16                    break;
17                }
18                
19            }
20        }
21        return sb.toString();
22    }
23}