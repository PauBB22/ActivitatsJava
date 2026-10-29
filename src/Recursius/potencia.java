package Recursius;

public class potencia {
    static void main(String[] args) {
        System.out.printf("%d elevat a %d és %d .%n", 2, 4 , potencia(2,4));
        System.out.printf("%d elevat a %d és %d .", 2, 4 , potencia2(2,4));
    }
    public static int potencia(int b, int e){
        if (e==0){
            return  1;
        }
        else{
            return  b* potencia(b, e-1);

        }
    }
    public static int potencia2(int b, int e){
        if (e==0){
            return  1;
        }
        else if (e%2==0){
            return potencia2(b, e/2)*potencia2(b, e/2);
        }
        else{
            return potencia2(b, e/2)*potencia2(b, e/2)*b;
        }
    }
}
