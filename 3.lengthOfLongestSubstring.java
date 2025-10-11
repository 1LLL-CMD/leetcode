import java.util.ArrayList;
import java.util.List;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<String>Substring=new ArrayList<>();
        int startIndex=0;
        for(int i=0;i<s.length();i++){
        int repeatIndex=s.indexOf(s.charAt(i),startIndex);
        if(repeatIndex!=-1&&repeatIndex<i){
        Substring.add(s.substring(startIndex,i));
        startIndex=repeatIndex+1;
        }
        }
        Substring.add(s.substring(startIndex));
        int maxLength=0;
        for(String str:Substring){
            maxLength=Math.max(maxLength,str.length());
        }
        return maxLength;}
}
