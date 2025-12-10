import java.util.Scanner;

public class calculamedia {
    public static void main(String[]args) {
        double[] notas = new double[8];
        Scanner entrada = new Scanner(System.in);

        for(int x=0;x<8;x++){
            System.out.println("digite a nota"+x+";");
            notas[x] = entrada.nextDouble();
        }
        //Cálculo médias bimestrais
        double bim1=(notas[0]+notas[1])/2;
        double bim2=(notas[2]+notas[3])/2;
        double bim3=(notas[4]+notas[5])/2;
        double bim4=(notas[6]+notas[7])/2;

        //Cálculos médias semestrais
        double sem1=(bim1+bim2)/2;
        double sem2=(bim3+bim4)/2;

        //Cálculo média final
        double mediaFinal=(sem1+sem2)/2;
        
        System.out.println("______________________________________");
        System.out.println("1° bimestre: "+bim1);
        System.out.println("2° bimestre: "+bim2);
        System.out.println("3° bimestre: "+bim3);
        System.out.println("4° bimestre: "+bim4);
        System.out.println("____________________________________");
        System.out.println("1° bimestre: "+sem1);
        System.out.println("2° bimestre: "+sem2);
        System.out.println("____________________________________");
        System.out.println("media final: "+mediaFinal);
        System.out.println("____________________________________");
        entrada.close();


    }

     }  