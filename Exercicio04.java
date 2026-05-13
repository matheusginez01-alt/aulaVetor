package aulaVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio04 {

    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<Integer>();

        int soma = 0;

        Scanner ler = new Scanner(System.in);

        for (int i=0; i<5; i++){
            System.out.println("Informe o número "+i+"...:");
            numeros.add(ler.nextInt());
        }
        for (int i: numeros){
           soma +=i;
        }
        System.out.println("O resultado da soma é "+soma);

        ler.close();
    }

}
