package model;
public class Produto {
    private String nome;
    private double preco;
    private boolean status = true;
    private int quantidade;
    

    public Produto(String nome, double preco, boolean status, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.status = status;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean getStatus(){
        return status;
    }

    public void setStatus(boolean status){
        this.status = status;
    }

    public boolean isStatus(){ return status;}

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}