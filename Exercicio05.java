package aulaVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<Integer>();

        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe o número " + (i + 1) + ":");
            numeros.add(ler.nextInt());
        }

        System.out.println("Os números pares são: ");

        for (Integer par : numeros) {
            if (par % 2 == 0) {
                System.out.print(par +" ");
            }
        }

        ler.close();
    }
}
    