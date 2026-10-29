package sequencials;
import java.util.Scanner;
import static java.lang.Math.PI;
public class Areacercla {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);
        //input Radi
        System.out.print("Radi del cercla");
        int r = input.nextInt();
        //calcul de l'àrea
        double area = r*r*PI;
        //ouput àrea
        System.out.println ("Area: " + area);
    }
}
