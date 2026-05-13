package aulaVetor;

import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {

    String a[] = new String[5];

        Scanner ler = new Scanner(System.in);

        for (int i =0; i<5; i++){
            System.out.println("Informe o nome "+i+"..:");
            a[i]= ler.next();
        }
        for (int i =0; i<5; i++){
            System.out.println(a[i]);
        }
        ler.close();
    }
}
