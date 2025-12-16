package Exercicio22;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
       System.setOut(new java.io.PrintStream(System.out, true, 
               "UTF-8"));

        Scanner leitor = new Scanner(System.in, "UTF-8");
        float totalCusto = 0.00f;
        float totalVenda = 0.00f;
        float custoProduto;
        float vendaProduto;
        String nomeProduto;
        int i = 0;
        for(; i < 40; i++){
            System.out.println("Nome do produto: ");
            nomeProduto = leitor.nextLine();
            System.out.println("Valor de custo do produto: ");
            custoProduto = leitor.nextFloat();
            leitor.nextLine();
            System.out.println("Valor de venda do produto: ");
            vendaProduto = leitor.nextFloat();
            leitor.nextLine();
            
            totalCusto = totalCusto + custoProduto;
            totalVenda = totalVenda + vendaProduto;
            
            if(vendaProduto - custoProduto > 0){
                System.out.println("Houve lucro");
            } else if (vendaProduto - custoProduto == 0){
                System.out.println("Houve um empate entre "
                        + "o preço de custo e o preço de venda");
            } else {
                System.out.println("Houve prejuízo");
            }
            System.out.println(nomeProduto + " - " + 
                    "Preço de Custo: R$" + custoProduto +
                    "\nPreço de Venda: R$" + vendaProduto);
        }
        
        System.out.println("Média de Custo: R$" + totalCusto/i);
        System.out.println("Média de Venda: R$" + totalVenda/i);
    }
}
