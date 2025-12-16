package Exercicio04;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true,
                "UTF-8"));
        Scanner leitor = new Scanner(System.in);

        Invoice fatura = new Invoice("0", "", 0,
                0.0f);

        System.out.println("Número item: ");
        fatura.setNumItem(leitor.nextLine());

        System.out.println("Descrição Item: ");
        fatura.setDescItem(leitor.nextLine());

        System.out.println("Quantidade de Itens: ");
        fatura.setQtdItem(leitor.nextInt());
        leitor.nextLine();

        System.out.println("Preço Unitário: ");
        fatura.setPrecoItem(leitor.nextFloat());
        leitor.nextLine();

        System.out.println("Número item: " + fatura.getNumItem());
        System.out.println("Descrição Item: " + fatura.getDescItem());
        System.out.println("Quantidade de Itens: " + fatura.getQtdItem());
        System.out.println("Preço Unitário: R$" + fatura.getPrecoItem());

        System.out.println("Valor Fatura: R$" + fatura.getInvoiceAmount());
    }
}
