
import java.util.Scanner;

public class factorialusingfunction {
    public static int CalcFact(int num ) {

        
         int factorial = 1;

        for(int i = 1; i<=num;i++){
        factorial = factorial*i;
       


        }
         return factorial;
       
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        
        System.out.println("Factorial of the entered number is : " +CalcFact(a));

        
    }
}
