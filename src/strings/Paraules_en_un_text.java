package strings;

public class Paraules_en_un_text {
    static void main(String[] args) {
       String p = " ";//text
       //subestring(x+1)fer bulces

       int posBlanc = p.indexOf(' ');
       String nouP = p.substring(posBlanc+1);

    }
}
