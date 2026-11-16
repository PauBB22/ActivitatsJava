package tot1rTrimestre_Repas;

import condicionals.Switch;

public class RepasJAVA {
    static void main(String[] args) {
        //Assignatura perq el programa funcioni

        //1.Declaració de variables(tipus nom;)
        int edat = 16;
        float pes = 75.3f;
        String nom;
        boolean casat=true;
        char grup;

        //2.Declaració de Constants(final tipus NOM=valor;
        final int NUM_ALUMNES = 10;
        //3.Operacions aritmètiques(+,-,*,/,%)%=resta de la divisió
        edat = edat+1;
        pes = pes*2;

        //4.Operacions booleans(&&,||,!,<,<=,>,>=,!=,==)
        boolean retirat= (edat >60) && ! casat;
        boolean menor = (edat<=17)|| (pes<35);

        //5.Operacions d'assiganció(=,+=,-=,*=,/=,%=)
        edat=44;
        edat += 5;
        pes *= 2;

        //7.Estructures condicionals(if,else,if else,switch,operador condicional)
        if(edat>=18){ }
        if (edat>=18){} else{}
        if (edat < 5){} else if(edat<10){} else{}
        switch (edat){
            case 10:{break; }
            case 20:{break; }
            default:{ }
        }
        boolean majorEdat = edat>=18?true : false;
        String etiqueta = edat>65 ? "JUBILAT":"TRABALLANT";

        // 8.Estrucutres interactives(bucles)-(while,do-while,for)
        //tots els bucles tenen tres parts; int.-condició.-update.
        int x= 0;
        while (x<10){
            x++;
        }
        int y=0;
        do{
            y++;
        }while(y<10);
        for(int z=0; z<10;z++){ }
        for(int a=0, b=10; a<5 && b>5;a++,b--){ }

        //6.Operacions amb Strings
        nom="Paquita";
        int llarg =nom.length();//7-paco te 4lletres
        char c =nom.charAt(2); // 'q'
        int posA = nom.indexOf('a');//posició de la lletra,resultat 1
        int posA2= nom.lastIndexOf('a');//6
        String tros1 =nom.substring(3);//"uita"
        String tros2 =nom.substring(2,5);//"qui"
        String majuscules =nom.toUpperCase();//"PAQUITA"
        String minuscules =nom.toLowerCase(); //"paquita"
        String nom2 = nom.replace('a','e');//Pequite
        String nomComplet = nom +" " +"Perez";//paquita perez
        String nomComplet2 = nom.concat(" Perez");//paquita perez

        //9.Arrays
        String[] germans ={"Pau","Pep","Paco"};//definim tres caselles
        germans[1]="Joselu"; //Canvia pep per joselu

        String[] fills = new String[4];
        for(int i=0;i<fills.length;i++){fills[i]="Fill "+1;}

        //Arrays2D
        int[][] a = {
                {2,5,6,4},
                {1,3,5,5},
                {0,5,8,9}

        };
        int numFiles=a.length;//3
        int numColumnes=a[0].length;//4

        for(int i=0; i<a.length;i++){
            for(int j=0;j<a.length;j++){

            }
        }
    //Cridades de funcions
    FaCosa();
    int valoRtorna = RetornaCosa();

    }

    //10.Funcions (declaració,cridada,parametres)
    public static void FaCosa(){ }
    public static int RetornaCosa(){return 0;}
    public static void funcioAmbParametres(int param1, char param2){}
    public static void Cridades(){}


}