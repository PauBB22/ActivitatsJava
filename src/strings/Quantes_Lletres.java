package strings;

import java.util.Scanner;

public class Quantes_Lletres {
    static void main(String[] args) {
        Scanner intput = new Scanner(System.in);

        System.out.println( "STRING: ");
        String s = intput.next();

        System.out.print("STRING lletra x lletra:   ");
        for(int i = 0; i < s.length(); i++){
            System.out.print(s.charAt(i));
        }
        System.out.print("STRING lletra x lletra el reves:  " );
        for( int i = s.length()-1; i >=0; i --) {
            System.out.print(s.charAt(i));
        }
    }
}
