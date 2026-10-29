package variables;
import java.util.Scanner;

public class Uni {
//demanar a les persones les següents preguntes:
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Què ete diven?");
        String nom = input.next();
        System.out.print("Quina edat tens?");
        int edat = input.nextInt();
        System.out.print("Quina grup sanguini tens?");
        char grup = input.next().charAt(0);
        System.out.print("Quina altura tens?");
        float altura = input.next().charAt(0);
        System.out.print("Quina altura tens?");
        boolean majorEdat = input.nextBoolean();
    }
}
