class Solution {
    public boolean isPalindrome(int x) {
        int origional=x;
        int palindrome=0;
    while(x>0){
        int digit=x%10;
        palindrome=palindrome*10+digit;
        x/=10;
    }
     
       
        return origional==palindrome;
    }
}