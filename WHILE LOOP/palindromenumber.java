
public class palindromenumber {

    public static boolean isPalindrome(int number) {
        int original = number;
        int rev = 0;
        while(number>0){
            int lastDigit = number%10;
            rev = rev*10+lastDigit;
            number = number/10;
  }   
  return original == rev;
    }

    public static void main(String[] args){
        int num = 1221;
        if(isPalindrome(num)){
            System.out.println(num +  "number is palindrome");

        }
            else{
                System.out.println("not palindrome");
            }


    }
}