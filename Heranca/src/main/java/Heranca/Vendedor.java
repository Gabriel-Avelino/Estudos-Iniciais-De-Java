package Heranca;

public class Vendedor extends Funcionario{
    private int totalVendas;
    private float comissaoVenda;
    
    public Vendedor(){
        super();
    }
    
    public float calcularSalario(){
        return super.getSalario()+(this.comissaoVenda * this.totalVendas);
    }

    public int getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(int totalVendas) {
        this.totalVendas = totalVendas;
    }

    public float getComissaoVenda() {
        return comissaoVenda;
    }

    public void setComissaoVenda(float comissaoVenda) {
        this.comissaoVenda = comissaoVenda;
    }
    
}
