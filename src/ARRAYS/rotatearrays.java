package ARRAYS;
public class rotatearrays {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    ;
    }
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 11, 13, 17};
        int n = arr.length;
        for(int i=0;i<n;i++) {
            System.out.print(arr[i]+" ");
        }
        int i = 0, j=n-1;
        while (i < j) {
            swap(arr, i, j);
            i++;
            j--;
        }
   }
}
