package Classes;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, 
               "UTF-8"));
        Scanner leitor = new Scanner(System.in, "UTF-8");
        Pessoa objetoPessoa = new Pessoa(70.0f, 1.70f);
        
        System.out.println("Peso: ");
        //objetoPessoa.peso = leitor.nextFloat();
        objetoPessoa.setPeso(leitor.nextFloat());
        leitor.nextLine();
        System.out.println("Altura: ");
        //objetoPessoa.altura = leitor.nextFloat();
        objetoPessoa.setAltura(leitor.nextFloat());
        leitor.nextLine();
        
        
        System.out.println("Peso = " + objetoPessoa.getPeso());
        System.out.println("Altura = " + objetoPessoa.getAltura());
        System.out.println("IMC = " + objetoPessoa.calcularImc());
    }
}
