
public class REVERSEMULTIAL {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int start =0;
        int end = arr.length - 1;
        int temp = arr[start];
       arr[ start] =arr[end];
        arr[end] = temp;
        start++;
        end--;
        System.out.println(arr);
    }
}


//            }
//            int start = arr[i];
//            int end = arr.length - 1;
//
////            int temp = arr[i];
//            arr[i] = arr[end];
//            arr[end] = temp;
//        start++;
//        end--;
//        }
//        System.out.println(arr);
//    }
//}
