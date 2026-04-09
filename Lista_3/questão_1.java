package Lista_3;

import java.util.Scanner;

public class questão_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salario;

        System.out.println("Digite o seu salário em reais,e veja se ele é alto ou baixo: ");
        salario = sc.nextDouble();
        sc.close();

        if (salario >= 0 && salario <= 2000){
            System.out.println("Salário baixo");
        }
        else {
            System.out.println("Salário alto");
        }
    }
}
