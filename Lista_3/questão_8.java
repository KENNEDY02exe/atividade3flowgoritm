package Lista_3;

import java.util.Scanner;

public class questão_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int numero;

        System.out.println("Digite um número, e descubra se ele é positivo e negativo:");
        numero = sc.nextInt();
        sc.close();

        if (numero > 0){
            System.out.println("POSITIVO");
        }
        else {
            if (numero == 0){
                System.out.println("ZERO");
            }
            else {
                System.out.println("NEGATIVO");
            }
        }
    }
}
