package aulaVetor;

import java.util.Scanner;

public class Exercicio02 {

    public static void main(String[] args) {
        int a[] = new int [5];
        int soma = 0;

        Scanner ler = new Scanner(System.in);

        for (int i =0; i<5; i++){
            System.out.println("Informe um valor "+i+"..:");
            a[i]= ler.nextInt();

            soma +=a[i];
        }
         if (soma > 30) {
            System.out.println("A soma dos valores é: " + soma);
        } else {
            System.out.println("A soma não é maior que 30.");
        }
        ler.close();
    }

}
