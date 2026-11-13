package ArraysMultidimencio.tresenratlla;

import ArraysMultidimencio.Dimencio2D;

public class Dimencio2_3enratlla {
    static void main(String[] args) {
        int[][] a = {
                {2, 7, 8, 0},
                {1, 2, 3, 4},
                {1, 0, 1, 5},
        };
       imprimirPosicions(a,2,5);
    }
    public static void imprimirPosicions(int[][]array,int a,int b){
        for(int i=0; i< array.length;i++){
            for(int j=0; j<array.length;j++){
                if(array[i][j]>= a && array[i][j]<=b){
                    System.out.printf("[%d][%d]: %d.%n", i,j,array[i][j]);
                }
            }
        }
    }
    public static int[][] matriuIdentitat(int n){
        int[][] array = new int [n][n];
        for(int i=0;i<array.length;i++){
            array[i][i] = 1;

        }
        return array;
    }

}
