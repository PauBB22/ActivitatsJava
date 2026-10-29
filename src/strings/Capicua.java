package strings;

import java.util.Scanner;

public class Capicua {

    static void main(String[] args) {
     Scanner input = new Scanner (System.in);
     System.out.println("Starting: " );
     String s = input.next();

     boolean palindorm = true;
     for(int i = 0;  i<s.length()/2; i++){
         if(s.charAt(i) !=s.charAt(s.length()-1-i)){
             palindorm=false;
         }
     }
     System.out.println("Palindrom: " + palindorm);

    }
}

