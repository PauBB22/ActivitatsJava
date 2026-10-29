package strings;
import java.util.Scanner;
public class Correu {
    static void main(String[] args) {
        Scanner intput = new Scanner(System.in);
        System.out.println( "Correu: ");
        String correu = intput.nextLine();

        int at = correu.indexOf('@');
        int dot = correu.indexOf('.');
        int llarg = correu.length();

        int nomUsuari = at;
        int domini = dot - at -1;
        int extencio = llarg - dot -1 ;

        char lletra1 = correu.charAt(0);


        if (at!=-1&& dot!= -1 &&
                nomUsuari>=3 && domini>= 3 &&(extencio==2 || extencio==3) &&
                Character.isLetter(lletra1) ){
            System.out.println("Correu vàlid.");
        }
        else {
            System.out.println("Correu no vàlid");
        }
    }
}
