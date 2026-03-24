package controller;

import repository.IProdutoRepository;
import repository.ProdutoRepositoryArrayList;
import model.Produto;

public class ProdutoController {
    private IProdutoRepository repo;
    
    public ProdutoController(){
        this.repo = new ProdutoRepositoryArrayList();
    }

    //Método de salvar o novo produto
    public void salvarProduto(String nome, double preco, boolean status, int quantidade) {
        Produto produto = new Produto(nome, preco, true, quantidade);
        repo.salvar(produto);
    }

    //Método de deletar o produto
    public boolean desativarProduto(String nome) {
        return repo.desativarProduto(nome);
    }

    //Método que retorna a lista de produto
    public void listarTodos() {
        if(repo.buscarTodos().isEmpty()){
            System.out.println("A lista está vazia");
        }else{
            repo.buscarTodos().forEach(p -> System.out.println("Nome: " + p.getNome() + ", preço: " + p.getPreco() + ", quantidade: " + p.getQuantidade()));
        }
    }

    //Método de pesquisa por nome
    public void buscarNome(String nome){
        repo.buscarProduto(nome).ifPresentOrElse(p -> System.out.println("Nome: " +p.getNome() + ", preço: " + p.getPreco() + ", quantidade: " + p.getQuantidade()), () -> System.out.println("Produto inexistente"));
    }

    //Método de alteração de preco
    public void modificarPreco(String nome, double novoPreco){
        repo.buscarProduto(nome).ifPresentOrElse(p ->{p.setPreco(novoPreco); System.out.println("Preco atualizado com sucesso!");}, () -> System.out.println("Ocorreu um erro!"));
    }

    public void modificarQuantidade(String nome, int novaQuantidade){
        repo.buscarProduto(nome).ifPresentOrElse(p -> {p.setQuantidade(novaQuantidade); System.out.println("Quantidade atualizada com sucesso!");}, () -> System.out.println("Ocorreu um erro!"));
    }
}

    
