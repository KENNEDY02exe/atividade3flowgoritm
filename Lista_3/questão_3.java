package Lista_3;

import java.util.Scanner;

public class questão_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int temperatura;

        System.out.println("Digite a temperatura em graus Celsius: ");
        temperatura = sc.nextInt();
        sc.close();

        if (temperatura > 40){
            System.out.println("Temperatura extremamente alta");
        }
        else {
            System.out.println("Temperatura dentro dos limites normais");
        }

    }
}
