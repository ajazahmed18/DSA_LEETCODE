class Solution {
    public boolean detectCapitalUse(String word) {
        int caps=0;
        for(int i=0;i<word.length();i++){
            if(Character.isUpperCase(word.charAt(i))){
                caps++;
            }
        }
        if(caps==0 || caps==word.length()){
            return true;
        }
        if(caps==1 && Character.isUpperCase(word.charAt(0))){
            return true;
        }
        return false;
    }
}