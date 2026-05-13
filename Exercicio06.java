package aulaVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio06 {

    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<Integer>();

        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe o número " + (i + 1) + ":");
            numeros.add(ler.nextInt());
        }
        for (int i : numeros) {
            if (i>0) {
                System.out.print("O número é positivo:"+i);
            }else {
                System.out.println("O número é negativo"+i);
            }
        }

        ler.close();
    }
}

