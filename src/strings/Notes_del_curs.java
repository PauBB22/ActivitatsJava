package strings;

import java.util.Scanner;

public class Notes_del_curs {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nota Primer trimestre:");
        int NP = input.nextInt();
        System.out.println("Nota Segon trimestre:");
        int NS = input.nextInt();
        System.out.println("Nota tercer trimestre:");
        int NT = input.nextInt();

        double NFinals = (0.2*NP) + (0.3*NS) + (0.5*NT);
        if(NFinals>=5){
            System.out.println("Aprovat");
        }

        System.out.println("Nota final: " + NFinals);


    }
}
