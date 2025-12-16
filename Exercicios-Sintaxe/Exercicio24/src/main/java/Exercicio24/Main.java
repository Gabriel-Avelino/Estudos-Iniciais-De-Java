package Exercicio24;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num = 1;
        char desejaContinuar = 's';
        Scanner leitorNum = new Scanner(System.in);
        while(desejaContinuar != 'n' && desejaContinuar != 'N'){
            System.out.println("Digite um numero : ");
            num = leitorNum.nextInt();
            leitorNum.nextLine();
            
            if(num > 0){
                System.out.println("Numero positivo");
            } else if (num < 0) {
                System.out.println("Numero negativo");
            } else{
                System.out.println("O numero zero foi digitado");
            }
            
            System.out.println("Deseja continuar?: ");
            desejaContinuar = leitorNum.next().charAt(0);
        }
    }
}
