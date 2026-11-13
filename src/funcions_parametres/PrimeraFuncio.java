package funcions_parametres;

public class PrimeraFuncio {
    static void main(String[] args) {
        imprimirNum();//crida a la clase de pucblic static void ...
        imprimirNumFins(5);
        imprimirNumDesdeFins(2, 15);
    }

    public static void imprimirNum(){
        for(int i = 1 ; i<=10; i ++ ){
            System.out.println(i);
        }
    }
    public static void imprimirNumFins(int n){
        for(int i = 1; i<=n; i++){
            System.out.println(i);
        }
    }
    public static void imprimirNumDesdeFins(int x, int y){
        for(int i = x; i<=y; i++){
            System.out.println(i);
        }
    }

}