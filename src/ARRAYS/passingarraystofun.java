package ARRAYS;

public class passingarraystofun {
    public static void reverse(int[] ar){
        int n=7;
        int[] br=new int[ar.length];
        for(int i=0;i<n;i++){
            for(int j=n-1; j>i;j--)
               br[i]=ar[j];
            System.out.print(br[i] + " ");
        }
        System.out.println();

    }
        public static void main (String[] args){
        int[] ar={10,20,30,40,50,60,70};
        int n= 7;
        for(int i=0;i<n;i++){
            System.out.print(ar[i] + " ");
            reverse(ar);

        }
    }
}
