package Exercicio20;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, 
               "UTF-8"));
        char desejaContinuar = 'S';
        int veiculos = 0;
        int carrosAte2000 = 0;
        float valorCarro = 0;
        float desconto = 0;
        int anoCarro;
       
        Scanner leitor = new Scanner(System.in);
        while (desejaContinuar != 'N' && desejaContinuar != 'n'){
            System.out.println("Ano do veículo: ");
            anoCarro = leitor.nextInt();
            leitor.nextLine();
            
            System.out.println("Valor do veículo: ");
            valorCarro = leitor.nextFloat();
            leitor.nextLine();
            
            veiculos = veiculos + 1;
            
            if(anoCarro <= 2000){
                desconto = (valorCarro * 12)/100;
            } else{
                desconto = (valorCarro * 7)/100;
                carrosAte2000 = carrosAte2000 + 1;
            }
            
            valorCarro = valorCarro - desconto;
            
            System.out.println("Desconto = R$" + desconto);
            System.out.println("Preço Final = R$" + valorCarro);
            
            System.out.println("Deseja continuar a cadastrar (S/N)? ");
            desejaContinuar = leitor.nextLine().charAt(0);
        }
        
        System.out.println("Total de Carros Semi Novos: " + carrosAte2000);
        System.out.println("Total de carros: " + veiculos);
    }
}
