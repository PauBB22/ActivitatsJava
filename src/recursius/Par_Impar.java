package recursius;
public class Par_Impar {
    static void main(String[] args) {
        System.out.printf("%d és par? %b.%n", 0,par (0));
        System.out.printf("%d és impar? %b.%n", 0,impar (0));
    }
    public static boolean par(int n){
        if(n==0){return  true;}
        else{return impar(n-1);}
    }
    public static boolean impar(int n){
        if(n==0){return  false;}
        else{return par(n-1);}
    }

}