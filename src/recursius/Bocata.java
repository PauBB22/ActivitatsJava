package recursius;

public class Bocata {
    static void main(String[] args) {
            String bocata = "Bocatademortadela";
            menjar(bocata);

    }
   public static String mossegar(String b){
       int mida = (int)(Math.random()*3+1);//casting, convertir un boolean en int
        return b.substring(0,mida);
   }
   public static boolean ésTragable (String b){return b.length() <=4;}
   public static void tragar (String b){
        System.out.print(b);
        System.out.println(" Ñam!!");
    }
   public static String llevar(String b, String t){return b.replaceFirst(t, "");}
   public static void menjar (String b){
        if(ésTragable(b)){
            tragar(b);
        }
        else {
            String boci = mossegar(b);
            String resta = llevar(b,boci);
            menjar(boci);
            menjar(resta);}

   }
}