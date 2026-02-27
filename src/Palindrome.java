import java.util.*;
public class Palindrome {
        public boolean isPalindrome(int x) {
            int n=x;
            int result=0;
            while(n>0){
                int temp=n%10;
                result = result*10+temp;
                n=n/10;
            }
            if(result==x){
                return true;
            }
            return false;
        }
    public static void main(String[] args){
            Palindrome p = new Palindrome();
            int x =83;
            System.out.println(p.isPalindrome(x));
    }
    }