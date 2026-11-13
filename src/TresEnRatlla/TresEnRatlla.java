package TresEnRatlla;

import java.util.Scanner;

public class TresEnRatlla {

    public enum VALOR {BUIDA,CERCLE,CREU};
    public static VALOR[][] tauler;

    public enum RESULTAT {EN_JOC, GUANYADOR_A,GUANYADOR_B,EMPAT};
    public static RESULTAT resultat;

    public enum TORN {JUGADOR_A,JUGADOR_B};
    public static TORN torn;
    public static int numTirades;

    static void main(String[] args) {
        Scanner input =new Scanner(System.in);

        inicialitzaPartida();//no retorna res per això és un void
        mostrarTauler(tauler);//és un void
        while(!partidaAcabada()){
            ferTrirada(input,torn,tauler);
            resultat = comprovaResultat(tauler);
            torn = canviarTorn(torn);
        }
    }
    public static void inicialitzaPartida(){}
    public static void mostrarTauler(VALOR[][] t){}
    public static boolean partidaAcabada(){return false;}
    public static void ferTrirada(Scanner input,TORN torn, VALOR[][] t){}
    public static RESULTAT comprovaResultat(VALOR[][] t){return RESULTAT.EN_JOC;}
    public static TORN canviarTorn(TORN torn){return TORN.JUGADOR_A;}
}