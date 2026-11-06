package Arrays;
//crear arrays
public class FuncionsArrays {
    static void main(String[] args) {
        ExemplesArrays.ImprimirArray2(numsEntre(4,8));
        System.out.println();
        int[]copia =numsEntre(1,8);
        ExemplesArrays.ImprimirArray2(copiaArray(copia));
        System.out.println();
        ExemplesArrays.ImprimirArray2(reverseArray(copia));
        System.out.println();
        ExemplesArrays.ImprimirArray2(subarray(copia,2,5));
    }
    public static int[] numsEntre(int a,int b){
        int[] array =new int [ b-a+1]; // 1) Crear array de llargada adequada
        for (int i=0; i<array.length; i++){array[i] = a+i;}// 2) Emplenar caselles
        return array; // 3) Retorna l'array
    }
    public static int[] copiaArray(int[] nums){
        int[] array = new int [nums.length];
        for( int i=0; i< array.length;i++){array [i]= nums[i];}
        return array;
    }
    public static int[] reverseArray(int[]nums){
        int[] array = new int[nums.length];
        for(int i=0; i< array.length;i++){
         array[i]= nums[nums.length-1-i];
        }
        return array;
    }
    public static int[] subarray (int [] nums, int a, int b){
        int[]array= new int [b-a+1];
        for(int i =0; i<array.length; i++){
            array[i] = nums[a+i];
        }
        return array;
    }
}