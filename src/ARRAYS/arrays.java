package ARRAYS;
import java.util.Arrays;

import static ARRAYS.rotatearrays.swap;

public class arrays {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}
//
//
//
//
//        static void swap(int[] arr, int start, int end) {
//        while (start > end) {
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//        }
//        start++;
//        end--;
//    }
//}
//
//
//
//
//
////            }
////            int start = arr[i];
////            int end = arr.length - 1;
////
//////            int temp = arr[i];
////            arr[i] = arr[end];
////            arr[end] = temp;
////        start++;
////        end--;
////        }
////        System.out.println(arr);
//    }
//}


