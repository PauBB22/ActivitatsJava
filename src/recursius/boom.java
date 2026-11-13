package recursius;

public class boom {
    static void main(String[] args) {
        compteEnrera(3);
    }

    public static void compteEnrera( int n){
        if(n==0){
            System.out.println("BOOOOOOM!!!!!!");
        }
        else{
            System.out.print(n+", ");
            compteEnrera(n-1);
        }
    }
}
