import java.util.*;
class Sum2 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the terms n: ");
        int n = sc.nextInt();
        int i, Sum = 0;
        for (i = 2; i < n; i++) {
            Sum = Sum + i;
        }
        System.out.print(" the sum on n terms " + Sum);
    }

}