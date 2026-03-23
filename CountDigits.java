import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = 0;
        int original_n = n;
        while(n > 0){
            n = n / 10;
            num++;
        }
        System.out.println("Number of digits in "+ n +" = " + num);

    }
}
