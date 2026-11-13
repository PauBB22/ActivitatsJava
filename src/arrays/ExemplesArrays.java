package arrays;
public class ExemplesArrays {
    static void main(String[] args) {
        int[] edats = {16, 1, 5, 27};     //Array[]
        String[] noms = {"Paco", "Maria","Joan","Pep","Pere"};

        noms[0]="Paquito";
        edats[1]=10;
        edats[0]+=2;

        System.out.printf("%s té %d.%n", noms[2], edats[0]);
        //Imprimir ascedentment l'array
        for (int i=0; i<noms.length;i++){
            System.out.println(noms[i]+"\t");
        }
        System.out.println();
        //imprimir descendentment l'array
        for (int i=noms.length-1; i>=0;i--){
            System.out.println(noms[i]+"\t");
        }

        ImprimirArray(noms);
        ImprimirArray2(edats);
        System.out.println("Suma: "+SumaArray(edats));
        System.out.println("Mitjana: "+MitjanaArray(edats));
        System.out.println("Mitjana: "+MitjanaArray2(edats));
        System.out.println("max: "+MaxArray(edats));
        System.out.println("min: "+MinArray(edats));
        System.out.println("tots: "+Tots0000(edats));
    }

    public static  void ImprimirArray(String[] array){
        for(int i=0; i<array.length;i++) {
            System.out.printf("[%d]:%s%n", i, array[i]);
        }
    }
    public static  void ImprimirArray2(int[] array){
        for(int i=0; i<array.length;i++) {
            System.out.printf("[%d]:%s%n", i, array[i]);
        }
    }
    public static int SumaArray(int[]array){
        int total=0;
        for(int i=0; i<array.length;i++){
            total+=array[i];
        }
        return total;
    }
    public static float MitjanaArray(int[]array) {
        float total = 0;
        for (int i = 0; i < array.length; i++) {
            total += array[i];
        }
        return total/array.length;
    }
    public static float MitjanaArray2(int[]array) {
        return SumaArray(array) / (float)array.length;
    }
    public static int MaxArray(int[]array){
        int max=array[0];
        for(int i=1; i<array.length;i++){
            if (array[i]>max){max = array[i];}
        }
        return max;
    }
    public static int MinArray(int[]array){
        int min=array[0];
        for(int i=1; i<array.length;i++){
            if (array[i]<min){min = array[i];}
        }
        return min;
    }
    public static boolean Tots0000(int[] array){
        for(int i=0; i<array.length; i++){if(array[i] !=0){return false;}}
        return true;
    }
}