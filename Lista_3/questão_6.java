package Lista_3;

import java.util.Scanner;

public class questão_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade;

        System.out.println("insira sua idade:");
        idade=sc.nextInt();
        sc.close();


        if (idade >0 && idade <=12){
            System.out.println("infantil");
        }
        else{
            if (idade >=13 && idade <=17){
                System.out.println("adolescente");
            }
            else{
                if (idade >=18 && idade <=64){
                    System.out.println("adulto");
                }
                else{
                    System.out.println("idoso");
                }
            }
        }
    }
}
