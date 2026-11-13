package arraysMultidimencio;

public class Dimencio2D2 {
    static void main(String[] args) {
        int[][] a = {
                {2, 7, 8, 0},
                {1, 2, 3, 4},
                {1, 0, 1, 5},
        };
        int[][] b = {
                {3, 5, 0, 2},
                {8, 3, 2, 7},
                {9, 5, 7, 8},
        };
        int[][] suma = sumaArrays2D(a, b);
        int[][] producte = productEscalar(2, a);
        Dimencio2D.ImprimirArray2DFiles(suma);
        System.out.println();
        Dimencio2D.ImprimirArray2DFiles(producte);
    }
    public static int[][] sumaArrays2D(int[][] a, int[][] b) {
        int[][] array = new int[a.length][a[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                array[i][j] = a[i][j] + b[i][j];
            }
        }
        return array;
    }
    public static int[][] productEscalar(int k, int[][] a) {
        int[][] array = new int[a.length][a[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                array[i][j] = k * a[i][j];
            }
        }
        return array;
    }
    public static boolean SonIguals(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            return false;
        } else {
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b[0].length; j++) {
                    if (a[i][j] != b[i][j]) {
                        return false;
                    }
                }
            }
        }
        return true;

    }
}