/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author izabe
 */
public class LeitorAutomato {
    
    public static String[] prepararDados(String conteudo) {
        String[] linhas = conteudo.split("\\n");
        return linhas;
                     
    }
    
    public static List<Transicao> getListTransicao(String[] linhas) {
        List<Transicao> listTransicao = new ArrayList<>();

        for (int i = 2; i < linhas.length; i++) {
            
            //pegar o conteudo da linha tirando espacos vazios
            String linha = linhas[i].trim();
            
            
            if (linha.trim().isEmpty()) continue;
            
            //pega a linha e quabra toda vez que entrar ;
            //ele cria um array com os pedacos 
            String[] letras = linha.split(";");

            
            //garante que tem os 3 componentes
            if (letras.length >= 3) {
                //limpa dnv par nao ter espaco
                String estadoOrigem = letras[0].trim();
                String simbolo = letras[1].trim();
                String estadoDestino = letras[2].trim();

                Transicao regra = new Transicao(estadoOrigem, simbolo.toCharArray()[0], estadoDestino);
                listTransicao.add(regra);
            }
        }

        return listTransicao;
    }
    
    public static List<String> getListEstadosFinais(String[] linhas) {
        List<String> estadosFinais = new ArrayList<>();
        
        String estadosFinaisString = linhas[1];
        String[] estados = estadosFinaisString.split(";");
        
        estadosFinais.addAll(Arrays.asList(estados));
        
        return estadosFinais;
    }
    
    public static String getEstadoInicial(String[] linhas) {
        
        return linhas[0];
    }
    
    public static List<Palavra> getPalavras(String[] linhas) {
        
        List<Palavra> listPalavra = new ArrayList<>();
        
        for (String palavra : linhas) {
            Palavra p = new Palavra(palavra);
            listPalavra.add(p);
        }
        
        return listPalavra;
        
    }
}
