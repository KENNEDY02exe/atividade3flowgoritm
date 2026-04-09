package Lista_3;

import java.util.Scanner;

public class questão_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2, num3, maior;

        System.out.println("Descubra qual o maior entre 3 números!");
        System.out.println("Digite 1° número: ");
        num1 = sc.nextInt();
        System.out.println("Digite 2° número: ");
        num2 = sc.nextInt();
        System.out.println("Digite 3° número: ");
        num3 = sc.nextInt();
        sc.close();

        if (num1 > num2 && num1 >  num3){
            maior = num1;
        }
        else {
            if (num2 > num1 && num2 > num3){
                maior = num2;
            }
            else{
                maior = num3;
            }
        }
        System.out.println("Maior número: "+maior);

    }
}
