import java.util.Scanner;

class Arith{
    int add(int a, int b){
        int ans = a + b;
        return ans;
    }
}
public class Algebra {
    public static void main(String[] args) {
        Arith arith = new Arith();
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum of input number is");
    }
}
