package ARRAYS;
//import java.util.Scanner;
public class TAKINGINPUT {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the size of array");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i <= n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        for (int i = 0; i <= n; i++) {
//            if (arr[i] < 35)
//            System.out.print(i + " ");
//        }
//    }
//}
        int[] marks = {100, 32, 27, 30, 50, 76, 68, 96, 34, 56, 85};
        int s=0;
        for (int i = 0; i < marks.length; i++) {
//            if (marks[i] < 35)
//                System.out.print(i+" ");
            s += marks[i];
        }
            System.out.print(s);

        }
    }







