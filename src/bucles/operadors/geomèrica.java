package bucles.operadors;
import java.util.Scanner;
public class geomèrica {    static void main(String[] args) {
    Scanner input =  new Scanner(System.in);
    System.out.println("N: ");
    int n= input.nextInt();
    int p=1;
    for( int i = 0; i<n; i++){
            p = p + n;

        System.out.println("2elevat a "+ i +"és "+ p );
        }
    }
}
