package Arrays;

public class ArraysPrimers {
    static void main(String[] args) {
        int[] primers= arraysPrimers(10);
        ExemplesArrays.ImprimirArray2(primers);

    }
    public static int[] arraysPrimers(int q){
        int[]array =new int[q];
        int n = 2;
        int trobats = 0;
        while(trobats<q){
            while (!esPrimer(n)){
                n++;
            }
            array[trobats]=n;
            trobats++;
            n++;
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
