package view;

import java.util.InputMismatchException;
import java.util.Scanner;

import controller.ProdutoController;

public class MenuView {

    private Scanner sc = new Scanner(System.in);
    private ProdutoController controller = new ProdutoController();

    //Método Orquestrador
    public void iniciarSistema(){
        while(true){

            mostrarMenu();

            // Chama o leitor e Guarda o que ele retornou
            int resposta = lerOpcaoUsuario();

            if(resposta == 7){
                System.out.println("Encerrando...");
                break;
            }

            sc.nextLine();

            processarEscolha(resposta);

            esperar();
            
        }
    }

    public void mostrarMenu(){   
            System.out.println("O que você deseja fazer?");
            System.out.println("1 - Listar todos os produtos");
            System.out.println("2 - Buscar pelo nome");
            System.out.println("3 - Cadastrar novo produto");
            System.out.println("4 - Deletar um produto");
            System.out.println("5 - Modificar preço");
            System.out.println("6 - Modificar  quantidade");
            System.out.println("7 - Sair");     
    }

    public int lerOpcaoUsuario(){
        //Protetor caso o usuário digite algo errado
        try{
        System.out.println("Escolha uma opção: "); 
        return sc.nextInt();   
        }catch(InputMismatchException e){
            System.out.println("Por favor digitar só número de 1-7.");
            sc.nextLine();
            return lerOpcaoUsuario();
        }
    }

    public void processarEscolha(int resposta){
           if(resposta == 1) {
            controller.listarTodos();
        } else if(resposta == 2) {
            System.out.println("Qual o nome do produto? ");
            controller.buscarNome(sc.nextLine());
        } else if(resposta == 3) {
            System.out.println("Nome: ");
            String nome = sc.nextLine();
            System.out.println("Preço: ");
            double preco = sc.nextDouble();
            System.out.println("Qual é a quantidade inicial: ");
            int quantidade = sc.nextInt();
            controller.salvarProduto(nome, preco, true, quantidade);
        } else if(resposta == 4) {
            System.out.println("Qual é o nome do produto?");
            String nome = sc.nextLine();
            controller.desativarProduto(nome);
        }else if(resposta == 5){
            System.out.println("Nome do produto que deseja alterar o preço: ");
            String nome = sc.nextLine();
            System.out.println("Qual será o novo preço?");
            double novoPreco = sc.nextDouble();
            controller.modificarPreco(nome, novoPreco);
        }else if(resposta == 6){
            System.out.println("Nome do prodiuto que deseja alterar a quantidade: ");
            String nome = sc.nextLine();
            System.out.println("Qual será a nova quantidade: ");
            int novaQuantidade = sc.nextInt();
            controller.modificarQuantidade(nome, novaQuantidade);
        }
        else {
            System.out.println("Opção inválida!");
        }
    } 
     

        public void esperar(){
             // Pausa de 1 segundos antes de voltar ao menu
        try {
            System.out.println("Voltando para o inicio");
            Thread.sleep(1000); // 1000 milissegundos = 2 segundos
        } catch (InterruptedException e) {
          System.out.println("Erro na pausa: " + e.getMessage());
        }

        }
        
}
