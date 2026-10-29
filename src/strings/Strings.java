package strings;

import java.util.Locale;

public class Strings {
    static void main(String[] args) {

        String nom ="Pau";
        System.out.println(nom);
        //Treure numeros
        int n = nom.length();//3
        int posA = nom.indexOf('a');//2
        int posC = nom.indexOf('C');//-1, no hi és
        int posDarreraA = nom.indexOf('a');//1
        //Treure lletres
        char primera = nom.charAt(0);//P
        char segona = nom.charAt(1); //a
        char darrera = nom.charAt(nom.length()-1); //u, darrera lletra
        //String
        String part1 = nom.substring(2); //u
        String part2 = nom.substring(1,2);//el primer entre,el segon no
        String junts = "alumna " + nom; // "alumna Pau
        String junts1 = nom + " alumna"; //Pau alumna
        String junts2 = nom.concat("alumna;"); //alummna Pau
        String alum = "estudiant";
        String junts3 = nom.concat(alum);
        String nomMaj = nom.toUpperCase(); //"PAU"
        String nomMin = nom.toLowerCase(); //"pau"
        String nom2 = nom.replace('a','e'); //Peu
        //False/True
        boolean començaP = nom.startsWith("P"); //"True"
        boolean començap = nom.startsWith("p"); //"False"
        boolean acabaU = nom.endsWith("u"); //True
        boolean acabaa = nom.endsWith("au"); //true


    }
}
