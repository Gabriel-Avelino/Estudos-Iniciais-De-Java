package Exercicio04;

public class Invoice {

    private String numItem;
    private String descItem;
    private int qtdItem;
    private float precoItem;

    public Invoice(String numItem, String descItem, int qtdItem,
            float precoItem) {
        this.setNumItem(numItem);
        this.setDescItem(descItem);
        this.setQtdItem(qtdItem);
        this.setPrecoItem(precoItem);
    }

    public double getInvoiceAmount() {
        return qtdItem * precoItem;
    }

    public String getNumItem() {
        return numItem;
    }

    public void setNumItem(String numItem) {
        this.numItem = numItem;
    }

    public String getDescItem() {
        return descItem;
    }

    public void setDescItem(String descItem) {
        this.descItem = descItem;
    }

    public int getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(int qtdItem) {
        if (qtdItem < 0) {
            this.qtdItem = 0;
        } else {
            this.qtdItem = qtdItem;
        }
    }

    public float getPrecoItem() {
        return precoItem;
    }

    public void setPrecoItem(float precoItem) {
        if (precoItem < 0) {
            this.precoItem = 0.0f;
        } else {
            this.precoItem = precoItem;
        }
    }
}
