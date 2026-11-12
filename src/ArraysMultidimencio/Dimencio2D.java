package ArraysMultidimencio;

public class Dimencio2D {

    static void main(String[] args) {
        float [][] notes = {
                {5,         6.95f,      3.9f,},
                {7.95f,     5.9f,       8,},
                {8,         8.35f,      8.23f},
        };
        imprimirArray2DFiles(notes);
        System.out.println();
        imprimirArray2DColumnes(notes);
        System.out.println();
        imprimirArray2Diagaonal(notes);
        System.out.println();
        imprimirArray2Diagaonal2(notes);

    }
    public static void imprimirArray2DFiles(float[][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]:\t", i);
            for (int j = 0; j < array[0].length; j++) {
                System.out.printf("%f\t", array[i][j]);
            }
            System.out.println();
        }
    }
    public static void ImprimirArray2DFiles(int[][] array){
            for(int i=0;i< array.length;i++){
                System.out.printf("[%d]:\t",i);
                for(int j=0;j<array[0].length;j++){
                    System.out.printf("%d\t", array[i][j]);
                }
                System.out.println();
            }

    }
    public static void imprimirArray2DColumnes(float[][] array){
        for(int j=0;j< array[0].length;j++){
            System.out.printf("[%d]:\t",j);
            for(int i=0;i<array.length;i++){
                System.out.printf("%f\t", array[i][j]);
            }
            System.out.println();
        }
    }
    public static void imprimirArray2Diagaonal(float[][] array){
        for(int i=0;i<array.length;i++){
            System.out.printf("%f\t",array[i][i]);
        }
    }
    public static void imprimirArray2Diagaonal2(float[][] array){
        for(int i=0;i<array.length;i++){
            System.out.printf("%f\t",array[array.length-1-i][i]);
        }
    }
}