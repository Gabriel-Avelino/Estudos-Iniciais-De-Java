package Classes;

import java.io.UnsupportedEncodingException;

public class Pessoa {
    //Atributoa
    private float peso;
    private float altura;
    
    //Método construtor
    public Pessoa(float peso, float altura){
        this.peso = peso;
        this.altura = altura;
    }
    
    //Métodos
    public float calcularImc (){
        return peso/(altura*altura);
    }
    
    //Métodos acessores
    public void setPeso(float peso){
        this.peso = peso;
    }
    
    public void setAltura(float altura){
        this.altura = altura;
    }
    
    public float getPeso(){
        return peso;
    }
    
    public float getAltura(){
        return altura;
    }
}
