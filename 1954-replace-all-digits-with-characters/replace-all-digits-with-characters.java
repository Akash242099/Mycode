class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            str.setCharAt(i,(char)((s.charAt(i-1)-'a')+Character.getNumericValue(s.charAt(i))+97));
        }
        return str.toString();
    }
}