class Solution {
    public String longestCommonPrefix(String[] strs) {
        String min=strs[0];
        for(int i=0;i<strs.length;i++){
            if(min.length()>strs[i].length()){
                min=strs[i];
            }
        }
        
        int mini=min.length();
        for(int i=0;i<strs.length;i++){
            int j = 0;
            while (j < mini && strs[i].charAt(j) == min.charAt(j)) {
                j++;
            }
            mini = j;
        }
        return strs[0].substring(0,mini);
    }
}