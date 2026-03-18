package model;
public class Produto {
    private String nome;
    private double preco;
    private boolean status = true;
    public Produto() {
        // construtor padrão, caso queira criar sem valores imediatos
    }

    public Produto(String nome, double preco, boolean status) {
        this.nome = nome;
        this.preco = preco;
        this.status = status;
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
}