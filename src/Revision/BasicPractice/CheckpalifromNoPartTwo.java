package Revision.BasicPractice;

public class CheckpalifromNoPartTwo {
    public boolean validPalindrome(String s) {
        int i = 0 ;
        int j = s.length() - 1;
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return (checks(s,i + 1,j) || checks(s,i,j-1));
            }
            i++;
            j--;
        }
        return true;
    }

    private boolean checks(String s, int i, int j) {
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
