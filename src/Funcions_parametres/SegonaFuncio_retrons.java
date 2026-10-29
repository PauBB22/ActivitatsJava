package Funcions_parametres;

public class SegonaFuncio_retrons {
    static void main(String[] args) {
        int resultat =SumaDosNum(3,7);
        System.out.println("Resultat: " + resultat);

        float preuIVA = afegirIVA(100);
        System.out.println("Preu amb IVA: " + preuIVA);
        float preuIva = afegirIva(100, 17);
        System.out.println("Preu amb iva: " + preuIva);
        System.out.println(numParell(4));

    }
    public static int SumaDosNum( int x, int y){
        int s = x+y;
        return s;//¡¡¡¡SEMPRE HA DE SER LA DARRERA FUNCIO!!!!!!
    }

    public static float afegirIVA(float p){
        float pIVA = p*1.21f;
        return pIVA;
    }

    public static float afegirIva (float p, float iva){
        float pIva = p*(1+ iva / 100);
        return pIva;
    }

    public static boolean numParell (int n){
        if (n%2==0){
            return true;
        }
        else{
        return false;
        }
    }

    public static String majuscules (String s){
        return s.toUpperCase();
    }

}