package aulaVetor;

import java.util.ArrayList;
import java.util.Arrays;

public class Exemplo03 {

    public static void main(String[] args) {
        String[] disciplinas = {"Matemática", "Filosofia", "História", "Física"};
        ArrayList<String> novaLista = new ArrayList<String>(Arrays.asList(disciplinas));
        novaLista.add("Geografia");
        novaLista.add("Língua Inglesa");

        for(String i: novaLista) {
            System.out.println("Diciplina: "+i);
        }
        
    }

}
