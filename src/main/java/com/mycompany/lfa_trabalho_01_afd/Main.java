/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lfa_trabalho_01_afd;


import java.util.List;
import java.util.Scanner;
import model.Automato;
import model.LeitorAutomato;
import model.Palavra;
import model.Transicao;
import model.file.FilePersistence;

/**
 *
 * @author izabe
 */
public class Main {

    public static String getAutomato() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha o automato (1 a 4)");
        System.out.println("1 - L = {w | entre dois a's de w, há quantidade par de b's }");
        System.out.println("2 - L = {w | entre dois b's de w, há quantidade impar de a's } ");
        System.out.println("3 - L = {w | w possua aa ou bb como sub palavra}");
        System.out.println("4 - L = {w | w tenha aa ou aba, como subpalavra } ");
        System.out.println("5 - Automato Personalizado (necessário preencher o arquivo Personalizado)");
        System.out.println("Escolha a sua opção");
        
        String opcao = sc.nextLine();
        
        switch (opcao) {
            case "1" -> {
                return "par_bs_entre_as.txt";
            }
            case "2" -> {
                return "impar_as_entre_bs.txt";
            }
            case "3" -> {
                return "subpalavra_aa_bb.txt";
            }
            case "4" -> {
                return "subpalavra_aa_aba.txt";
            }
            case "5" -> {
                return "personalizado.txt";
            }
        }
     
        return "-1";
    }
    
    public static void processarAutomato(List<Palavra> listPalavras, Automato automato) {
        for (Palavra p : listPalavras) {
            boolean valida = automato.processar(p.getPalavra());
            p.setStatus(valida);
        }
    }
    
    public static void mostrarResultados(List<Palavra> listPalavras) {
        for (Palavra p : listPalavras) {
            String status = "";
            if (p.getStatus()) {
                status = "valido";
            } else {
                status = "invalido";
            }
            
            System.out.println("A palavra " + p.getPalavra() + " e " + status);
        }
    }
    
    public static void main(String[] args) {
        
        //pegar o nome do arquivo que o usuario escolheu
        String filePathRegra = getAutomato();
        
        
        //cria o objeto que le e pega  todo o conteudo .txt 
        //para a string regras
        FilePersistence fPersistence = new FilePersistence();
        String regras = fPersistence.loadFromFile(filePathRegra);
        
        String[] linhasProntasRegras = LeitorAutomato.prepararDados(regras);
        
        //transforma o texto em objetos de transicao 
        List<Transicao> listTransicao = LeitorAutomato.getListTransicao(linhasProntasRegras);
        
        //identifica os estados finais e coloca em lista
        List<String> estadosFinais = LeitorAutomato.getListEstadosFinais(linhasProntasRegras);
        
        //identifica o estado inicial
        String estadoInicial = LeitorAutomato.getEstadoInicial(linhasProntasRegras);
        
        String filePathPalavra = "palavras.txt";
        String palavras = fPersistence.loadFromFile(filePathPalavra);
        String[] linhasProntasPalavras = LeitorAutomato.prepararDados(palavras);
        
        //a lista de palavras
        List<Palavra> listPalavras = LeitorAutomato.getPalavras(linhasProntasPalavras);
        
        Automato automato = new Automato(listTransicao, estadosFinais, estadoInicial);
        
        processarAutomato(listPalavras, automato);
        mostrarResultados(listPalavras);
    }
}
