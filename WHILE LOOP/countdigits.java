import java .util.*;

public class countdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int count = 0;
        int temp = n;
        while(temp!=0){
            temp = temp/10;
            count++;
        }
        System.out.println("total number of digits : " + count);


    }
    
}
