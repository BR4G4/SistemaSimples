package repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Produto;

public class ProdutoRepositoryArrayList implements IProdutoRepository {
    private List<Produto> listadeProdutos = new ArrayList<>();

    @Override
    //Salva o produto
    public void salvar(Produto produto){
        listadeProdutos.add(produto);
    }

    @Override
    //Retorna a lista de produtos
    public List<Produto> buscarTodos(){
        return listadeProdutos.stream().filter(p -> p.isStatus()).toList();
    }

    @Override
    //Buscar pelo nome
    public Optional<Produto> buscarProduto(String nome){
        return listadeProdutos.stream()
        .filter(p -> p.isStatus() && p.getNome().equalsIgnoreCase(nome))
        .findFirst();
    }

    //Desativar produto
    @Override
    public boolean desativarProduto(String nome){
        Optional<Produto> produtoOpt = buscarProduto(nome);

        if(produtoOpt.isPresent()){
            produtoOpt.get().setStatus(false);
            return true;
        }

        return false;
    }

    @Override
    public void modificarPreco(String nome, double novoPreco){
        buscarProduto(nome).ifPresent(p -> p.setPreco(novoPreco));      
    }

    @Override
    public void modificarQuantidade(String nome, int novaQuantidade){
        buscarProduto(nome).ifPresent(p ->p.setQuantidade(novaQuantidade));
    }

}
