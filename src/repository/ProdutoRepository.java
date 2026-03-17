package repository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import model.Produto;

public class ProdutoRepository {
    private List<Produto> listadeProdutos = new ArrayList<>();

    //Salva o produto
    public void salvar(Produto produto){
        listadeProdutos.add(produto);
    }

    //Retorna a lista de produtos
    public List<Produto> buscarTodos(){
        return Collections.unmodifiableList(listadeProdutos);
    }

    //Buscar pelo nome
    public Optional<Produto> buscarProduto(String nome){
        return listadeProdutos.stream()
        .filter(p -> p.getNome().equalsIgnoreCase(nome))
        .findFirst();
    }

    //Delete
    public boolean deletar(String nome){
        return listadeProdutos.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }

}
