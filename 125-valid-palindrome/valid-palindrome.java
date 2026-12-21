class Solution {
    public boolean isPalindrome(String s) {
        if(s.length()==0) return true;
        int i=0;
        String str="";
        s=s.toUpperCase();
        for(int l=0;l<s.length();l++){
            if((s.charAt(l)>='A' && s.charAt(l)<='Z')||(s.charAt(l)>='0'&& s.charAt(l)<='9')){
                str=str+s.charAt(l);
            }
        }
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}