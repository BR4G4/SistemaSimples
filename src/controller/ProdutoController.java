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
    public void salvarProduto(String nome, double preco, boolean status) {
        Produto produto = new Produto(nome, preco, true);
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
            repo.buscarTodos().forEach(p -> System.out.println(p.getNome() + " - " + p.getPreco()));
        }
    }

    //Método de pesquisa por nome
    public void buscarNome(String nome){
        repo.buscarProduto(nome).ifPresentOrElse(p -> System.out.println("Encontrado: " +p.getNome() + ", o seu preço é: " + p.getPreco()), () -> System.out.println("Produto inexistente"));
    }
}

    
