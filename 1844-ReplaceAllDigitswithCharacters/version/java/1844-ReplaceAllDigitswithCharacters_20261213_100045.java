// Last updated: 12/13/2026, 10:00:45 AM
class Solution {
    public String replaceDigits(String s) {
      StringBuilder str = new StringBuilder();

        for(int i=0;i<s.length();i++){
          if(i%2==0){
              str.append(s.charAt(i));
          }
          else{
            int k = s.charAt(i)-'0';
            int b =(int) s.charAt(i-1)+k;
              char a = (char) b;
              str.append(a);
            
          }
        }
        return str.toString();
        
    }
}