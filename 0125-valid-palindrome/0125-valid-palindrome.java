class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]","");
        s = s.toLowerCase();
        String original = s ;
        String reverse="";
        boolean isValid = false;

        for(int i = original.length()-1;i>=0;i--){
            reverse += original.charAt(i);
        }

        if(s.equals(reverse)){
            isValid = true;
            return isValid;
        }

        return isValid;
    }
}