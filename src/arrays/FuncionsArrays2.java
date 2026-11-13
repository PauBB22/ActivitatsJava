package arrays;

public class FuncionsArrays2 {
    static void main(String[] args) {
        int[] a={6,8,5,4};
        int[] b={3,7,2,1};
        System.out.printf("Són igulas els arrays? %b.%n",Sonigual(a,b));
        ExemplesArrays.ImprimirArray2(SumaArrays(a,b));
        System.out.println();
        ExemplesArrays.ImprimirArray2(UnioArrays(a,b));
        System.out.println();
        ExemplesArrays.ImprimirArray2(AlternantZipArrays(a,b));
        System.out.println();
        OrdreArrays(a);
        ExemplesArrays.ImprimirArray2(a);
    }

 public static boolean Sonigual(int[] a ,int[] b){
        if(a.length != b.length){return false;}
        else{
            for(int i=0; i< a.length;i++){
                if(a[i] != b[i]){return false;}
            }
            return true;
        }
 }
 public static int[] SumaArrays (int[] a,int []b){
        int[] array=new int [a.length];
        for(int i=0;i< a.length;i++){
            array[i] = a[i]+b[i];
        }
        return  array;
    }
 public static int[] UnioArrays(int[]a,int[]b){
        int[] array= new int [a.length + b.length];
        for(int i=0; i < array.length; i++){
            if(i<a.length){
                array[i]=a[i];
            }
            else {
                array[i]=b[i-a.length];
            }
        }
        return array;
 }
 public static int[] AlternantZipArrays(int[]a,int []b){
        int[]array= new int[a.length+b.length];
    for(int i=0; i < array.length; i++) {
        if (i%2==0) {
            array[i]=a[i/2];
        }
        else{
            array[i]=b[i/2];
        }
    } return array;}
 public static int[] OrdreArrays(int[]a){
        boolean canvis;
        do {
            canvis=false;
            for (int i = 0; i < a.length-1; i++) {
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;//Canviar es valor A=B-B=A
                    canvis = true;
                }
            }
        }while (canvis);
     return a;
 }
}