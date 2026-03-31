//Nome: Leonardo esteves Goncalves Filho   
//Matricula: 1261949296

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("digite um numero inteiro: ");
        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        if (numero % 2 == 0){
            System.out.println(numero + " o numero é par");
        } else {
            System.out.println(numero + " o numero é impar");
        }
    }
}
