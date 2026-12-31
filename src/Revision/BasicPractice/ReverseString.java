package Revision.BasicPractice;

public class ReverseString {
    public boolean isPalindrome(String s) {
        // Apply two pointer approach
        int i = 0;
        int j = s.length() - 1;
        while(i < j){
            if(Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }else if(Character.isLetterOrDigit(s.charAt(j))){
                j++;
            }else {
                if (Character.isLowerCase(s.charAt(i)) != Character.isLowerCase(s.charAt(j))) {
                    return false;
                }
            }
        }
        return true;
    }
}
