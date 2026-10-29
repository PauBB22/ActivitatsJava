package bucles;
import java.util.Scanner;
public class Exemple_break2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float total=0;
        int quants=0;
        while (true) {

            System.out.print("Continuar [S/N]: ");
            char resposta = input.next().charAt(0);

            if (resposta == 'S'|| resposta =='s') {
                System.out.println("Número: ");
                int n = input.nextInt();
                total += n;
                quants ++;
            } else {
                break;
            }
        }
        System.out.printf("El total és %f.%n.", total);
        System.out.printf("El total és %f.", total/quants);
        }
    }
