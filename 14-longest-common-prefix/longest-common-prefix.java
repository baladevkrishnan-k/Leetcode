
class Solution {
    public String longestCommonPrefix(String[] strs) {
     String r="";
     int max=Integer.MAX_VALUE;
     int c=0;
     if(strs.length==1) return strs[0];
     for(int i=1;i<strs.length;i++){
        for(int j=0;j<strs[0].length();j++){
            if(j<strs[i].length() && strs[i].charAt(j)==strs[0].charAt(j)){
                c++;
            }else{
                break;
            }
        }max=Math.min(max,c);
        c=0;
     }if(max==0 || max==Integer.MAX_VALUE) return "";
     return strs[0].substring(0,max);
    }
}