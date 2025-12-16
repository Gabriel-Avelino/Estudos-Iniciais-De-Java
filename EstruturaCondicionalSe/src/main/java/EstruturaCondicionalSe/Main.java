package EstruturaCondicionalSe;

public class Main {
    public static void main(String[] args) {
        int media = 10;
        
        /* OPERADORES RELACIONAIS
            >
            >=
            <
            <=
            ==
            !=
        */
        
        /* OPERADORES LÓGICOS
            &&
            ||
            !
        */
        
        if(media >= 7){
            if(media==10){
                //Aprovado com nota máxima
                System.out.println("Parabens! Voce foi aprovado com nota maxima");
            }else{
                //Aprovado
                System.out.println("Aprovado");
            }
        } else{
            //Reprovado
            System.out.println("Reprovado");
        }
    }
    
}
