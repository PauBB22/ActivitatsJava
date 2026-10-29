package strings;

import java.util.Scanner;

public class LletraALletra {
    static void main(String[] args) {
        Scanner intput = new Scanner(System.in);

        System.out.println( "STRING: ");
        String s = intput.next();

        System.out.print("Nums AS: " );
        int n = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i)=='A' || s.charAt(i)=='a'){
                n++;
            }
        }
        System.out.print("Nums AS: " + n );

    }
}
