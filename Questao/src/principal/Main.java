package principal;

import basicas.Contato;
import lista.Lista;

public class Main {

    public static void main(String[] args) {
        Lista agenda = new Lista();

        System.out.println("---Teste de Adição ---");
        agenda.adicionar(new Contato("Alycia", "Rua A1", "1111-1111"));
        agenda.adicionar(new Contato("Robson", "Rua B2", "2222-2222"));
        agenda.adicionar(new Contato("Carlos", "Rua C3", "3333-3333"));
        agenda.adicionar(new Contato("Enzo", "Rua D4", "4444-4444"));

        agenda.exibirLista();

        System.out.println("\n---Teste de Pesquisa ---");
        String nomePesquisa = "Carlos";
        Contato encontrado = agenda.pesquisarPorNome(nomePesquisa);
        if (encontrado != null) {
            System.out.println("Contato encontrado: " + encontrado);
        } else {
            System.out.println("Contato '" + nomePesquisa + "' não encontrado.");
        }

        System.out.println("\n---Teste de Remoção pelo Início ---");
        Contato removido1 = agenda.remover();
        System.out.println("Contato removido do início: " + removido1);
        agenda.exibirLista();

        System.out.println("\n---Teste de Remoção pela Posição ---");
        
        try {
            Contato removido2 = agenda.removerPorPosicao(1);
            System.out.println("Contato removido da posição 1: " + removido2);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }
        agenda.exibirLista();

        try {
            Contato removido3 = agenda.removerPorPosicao(0);
            System.out.println("Contato removido da posição 0: " + removido3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }
        agenda.exibirLista();

        System.out.println("\n---Teste de Remoção em lista vazia ---");
      
        try {
            agenda.removerPorPosicao(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado ao remover de lista com 1 elemento e posição errada, ou vazia: " + e.getMessage());
        }
        agenda.remover();
        agenda.exibirLista();
    }
}