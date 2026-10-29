package Recursius;

public class GirParaules {
    static void main(String[] args) {
        System.out.printf("%s al revés és %s", "Roma", girar("roma"));
    }
    public static String girar(String p){
        if(p.length()==1){return p;}
        else {
            char primera=p.charAt(0);
            String subparaula = p.substring(1);
            return girar(subparaula)+ primera;
        }
    }

}
