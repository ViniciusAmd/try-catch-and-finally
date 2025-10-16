import java.util.Scanner;

public class NumeroSorte{
    public static void main(String[] args){

        Scanner num = new Scanner(System.in);

        int numSorte = 0;


        try{
            System.out.print("Qual seu numero da Sorte? ");
        numSorte = num.nextInt();
        System.out.println("Numero da Sorte: " + numSorte);
            } catch (Exception e) {
                System.out.println("DIGITO ERRADO!!!!");
            } finally {
                System.out.println("Deixe uma curtida =D");
            }


    }
}