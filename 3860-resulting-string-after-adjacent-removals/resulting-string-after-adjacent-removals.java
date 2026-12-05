class Solution {
    public String resultingString(String s) {
         int n=s.length(),i=0,j=-1;
        StringBuilder str= new StringBuilder();

        while(i<n){
if( str.length()>0 && ((Math.abs(((str.charAt(str.length()-1)-'a')-(s.charAt(i)-'a')))==1) || (Math.abs(((str.charAt(str.length()-1)-'a')-(s.charAt(i)-'a')))==25))){
             str.setLength(str.length() - 1);
         }
         else {
            str.append(s.charAt(i));
            j++;
         }
         i++;
        }
        return str.toString();
    }
    }
