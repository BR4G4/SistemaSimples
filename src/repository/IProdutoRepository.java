package repository;

import java.util.List;
import java.util.Optional;

import model.Produto;

public interface IProdutoRepository {
    
    //Salva o produto
    public void salvar(Produto produto);

    //Retorna a lista de produtos
    public List<Produto> buscarTodos();
    
    //Buscar pelo nome
    public Optional<Produto> buscarProduto(String nome);

    //Desativar produto
    public boolean desativarProduto(String nome);

}
