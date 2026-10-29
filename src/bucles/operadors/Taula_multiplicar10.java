package bucles.operadors;
import java.util.Scanner;
public class Taula_multiplicar10 {
    static void main(String[] args) {
        //for dins un for
        for(int n=1; n<=10; n++) {
            System.out.println("taula de multiplicar" + n);
            for (int i = 1; i <= 10; i++) {//i++ = i+1
                System.out.println(n + "x" + i + "=" + n * i);
            }
            System.out.println();
        }
    }
}