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

            if(resposta == 5){
                System.out.println("Encerrando...");
            }

            sc.nextLine();

            processarEscolha(resposta);

            esperar();

        }
    }

    public void mostrarMenu(){   
        controller.salvarProduto("Arroz", 10);
            System.out.println("O que você deseja fazer?");
            System.out.println("1 - Listar todos os produtos");
            System.out.println("2 - Buscar pelo nome");
            System.out.println("3 - Cadastrar novo produto");
            System.out.println("4 - Deletar um produto");
            System.out.println("5 - Sair");     
    }

    public int lerOpcaoUsuario(){
        //Protetor caso o usuário digite algo errado
        try{
        System.out.println("Escolha uma opção: ");    
        }catch(InputMismatchException e){
            System.out.println("Por favor digitar só número de 1-5.");
            sc.nextLine();
            return lerOpcaoUsuario();
        }
        return sc.nextInt();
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
            sc.nextLine();
            controller.salvarProduto(nome, preco);
        } else if(resposta == 4) {
            System.out.println("Qual é o nome do produto?");
            String nome = sc.nextLine();
            controller.deletarProduto(nome);
        } else if(resposta == 5){
        } else {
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
