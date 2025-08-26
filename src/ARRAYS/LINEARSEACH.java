package ARRAYS;

public class LINEARSEACH {
    public static void main(String[] args) {
        int[] arr = {200, 67, 977, 456, 876, 345};
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i])
                max = arr[i];
        }
        System.out.println(max);
        {
            int smax = Integer.MIN_VALUE;
            for (int i = 0; i < arr.length; i++) {

                if (smax < arr[i] && arr[i]!= max)
                    smax = arr[i];
            }
            System.out.println(smax);
        }
    }
}




//        int text;
//        int[] num = new int[26];
//        text = num.length;
//        System.out.println(text);
//    }
//}
