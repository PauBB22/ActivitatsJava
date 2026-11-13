package funcions_parametres;

public class Parametres {
    static void main(String[] args) {
        int n = 5;
        System.out.println("N(main1): "+n);
        sumaUn(n);
        System.out.println("N( main2): "+n);
    }


    public static void sumaUn ( int n){
        System.out.println("N(funció1): "+n);
        n =n+1;
        System.out.println("N( funció2): "+n);

    }
}
