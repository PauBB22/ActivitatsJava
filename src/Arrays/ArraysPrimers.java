package Arrays;

public class ArraysPrimers {
    static void main(String[] args) {

    }
    public static int[] arraysPrimers(int q){
        int[]array =new int[q];
        int n =2;
        int trobats = 0;
        while(trobats<q){
            while (!esPrimer(n)){
                n++;
            }
            array[trobats]=n;
            trobats++;
        }
        return array;
    }
    public static boolean esPrimer(int n){
        int x=n-1;
        while(n%x !=0){
            x--;
        }
       return(x==1);

    }
}
