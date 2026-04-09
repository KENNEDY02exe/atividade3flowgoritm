package Lista_3;

import java.util.Scanner;

public class questão_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor, desconto,ValorFinal;




        System.out.println("insira o preço do produto:");
        valor= sc.nextDouble();
        if (valor<100){
            desconto= valor * 0.10;
            ValorFinal=valor-desconto;
        }
        else {
            ValorFinal = valor;
        }
        System.out.printf("Valor final: R$%.2f%n", ValorFinal);






    }
}
