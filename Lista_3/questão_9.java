package Lista_3;

import java.util.Scanner;

public class questão_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int temperatura;

        System.out.println("Digite a temperatura e descubra se está frio, agradável ou quente: ");
        temperatura = sc.nextInt();
        sc.close();

        if (temperatura < 15){
            System.out.println("Clima frio");
        }
        else{
            if (temperatura >= 15 && temperatura <= 25){
                System.out.println("Clima agradável");
            }
            else {
                System.out.println("Clima quente");
            }
        }
    }
}
