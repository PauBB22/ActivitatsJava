package bucles;

public class Exemple_contiue2 {
    static void main(String[] args) {
        for( float i=10; i>=-10; i--) {
            if (i == 0) {
                continue;
            }
            System.out.printf("%f : %f : %n", i, 1 / i);
        }

    }
}
