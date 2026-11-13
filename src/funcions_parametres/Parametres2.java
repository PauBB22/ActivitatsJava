package funcions_parametres;

public class Parametres2 {
    static void main(String[] args) {
        String s = "hola";
        System.out.println("S(main1): "+ s );
        Majuscles(s);
        System.out.println("S(main2): " +s);

    }
    public static void Majuscles ( String s){
      System.out.println("S(funsio1): " +s);
      s = s.toUpperCase();
      System.out.println("S(funsio2): " +s);
    }
}