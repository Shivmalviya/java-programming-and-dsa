import java.sql.SQLOutput;
import java.util.Scanner;
class input {
    public static void main(String[] args) {
        int a, b, c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number a:");
        a = sc.nextInt();
        System.out.println("Enter the second number b:");
        b = sc.nextInt();
        c = a + b;
        System.out.println("sum of first and second number is:" + c);
    }
}