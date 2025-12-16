package Heranca;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException, 
            UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, 
               "UTF-8"));
        Vendedor v = new Vendedor();
        SimpleDateFormat formater = new SimpleDateFormat("dd/MM/yyyy");
        Scanner leitor = new Scanner(System.in, "UTF-8");
        System.out.println("DADOS DO VENDEDOR");
        System.out.println("Nome: ");
        v.setNome(leitor.nextLine());
        System.out.println("CPF: ");
        v.setCpf(leitor.nextLine());
        System.out.println("Data de Nascimento: ");
        v.setDataNascimento(formater.parse(leitor.nextLine()));
        System.out.println("Salário: ");
        v.setSalario(leitor.nextFloat());
        leitor.nextLine();
        System.out.println("Comissão por venda: ");
        v.setComissaoVenda(leitor.nextFloat());
        leitor.nextLine();
        System.out.println("Quantidade de Vendas: ");
        v.setTotalVendas(leitor.nextInt());
        leitor.nextLine();
        
        Motorista m = new Motorista();
        System.out.println("DADOS DO MOTORISTA");
        System.out.println("Nome: ");
        m.setNome(leitor.nextLine());
        System.out.println("CPF: ");
        m.setCpf(leitor.nextLine());
        System.out.println("Data de Nascimento: ");
        m.setDataNascimento(formater.parse(leitor.nextLine()));
        System.out.println("Salário: ");
        m.setSalario(leitor.nextFloat());
        leitor.nextLine();
        System.out.println("CNH: ");
        m.setCnh(leitor.nextLine());
        
        System.out.println("Vendedor: " + v.getNome());
        System.out.println("Salário: R$" + v.calcularSalario());
        
        System.out.println("Motorista: " + m.getNome());
        System.out.println("Salário: R$" + m.getSalario());
        
    }
}
