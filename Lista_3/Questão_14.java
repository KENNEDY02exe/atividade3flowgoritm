package Lista_3;

import java.util.Scanner;

public class Questão_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nota;

        System.out.println("Insira a nota do aluno(a):");

        nota = sc.nextInt();

        if (nota >=7){
            System.out.println("O aluno esta aprovado");
        }
        else{
            System.out.println("O aluno esta reprovado");

        }

    }
}
