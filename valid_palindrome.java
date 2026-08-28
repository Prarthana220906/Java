 class valid_palindrome {
    public boolean isPalindrome(String s){
        int n= s.length();
        int i=0;
        int j=n-1;
        while(i<j){
            while(i<j && !(Character.isLetter(s.charAt(i)))&&!(Character.isDigit(s.charAt(i)))){
                i++;
            }
            while(i<j && !(Character.isLetter(s.charAt(j)))&&!(Character.isDigit(s.charAt(j)))){
                j--;
            }
            if(i>=j){
                return true;
            }
            if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
