public class reversenum {
    public static void main(String[] args) {
        int n = 1234;
        int rev = 0;

        while (n > 0) {
            int lastDigit = n % 10;      // extract last digit
            rev = rev * 10 + lastDigit;  // build reversed number
            n = n / 10;                  // remove last digit
        }

        System.out.println(rev); // Output: 4321
    }
}