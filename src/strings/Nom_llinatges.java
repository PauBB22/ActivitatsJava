package strings;
import java.util.Scanner;
public class Nom_llinatges
{
    static void main(String[] args) {
        Scanner intput = new Scanner(System.in);

        System.out.println( "Nom i llinatges: ");
        String nomllinatges = intput.nextLine();
        //System.out.println(nomllinatges);
        int posBlanc1 = nomllinatges.indexOf(' ');
        String nom = nomllinatges.substring(0, posBlanc1);
        System.out.printf("Nom: %s. %n", nom);

        int posBlanc2 = nomllinatges.lastIndexOf(' ');
        String llinatge1 = nomllinatges.substring(posBlanc1+1,posBlanc2);
        System.out.printf("1r llinatge: %s. %n", llinatge1);


        String llinatge2 = nomllinatges.substring(posBlanc2+1);
        System.out.printf("2n llinatge: %s. %n", llinatge2);
    }
}
