import java.util.Scanner;

public class Main {

    static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }
    /*
    Time Complexity: O(n)
    Explanation: function calls itself n times
    */


    static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }
    /*
    Time Complexity: O(n)
    Explanation: function processes each element once
    */


    static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }


    static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + sumPowers(b, n - 1);
    }
    /*
    Time Complexity: O(n^2)
    Explanation: sumPowers is called n times, each call computes power in O(n)
    */


    static void reversePrint(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reversePrint(n - 1, sc);
        System.out.print(x + " ");
    }
    /*
    Time Complexity: O(n)
    Explanation: function is called n times
    */


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Task 1:");
        System.out.println(sumSquares(4));

        System.out.println("Task 2:");
        int[] arr = {1, 2, 3, 4};
        System.out.println(sumArray(arr, arr.length));

        System.out.println("Task 3:");
        System.out.println(sumPowers(4, 3));

        System.out.println("Task 4:");
        int n = sc.nextInt();
        reversePrint(n, sc);
    }
}