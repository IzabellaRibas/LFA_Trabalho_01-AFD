/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;

/**
 *
 * @author izabe
 */
public class Automato {
    private final List<Transicao> listaTransicoes;
    private final List<String> listaEstadosFinais;
    private String estadoInicial = "";
    
    public Automato(List<Transicao> listaTransicoes, List<String> listaEstadosFinais, String estadoInicial) {
        this.estadoInicial = estadoInicial;
        this.listaEstadosFinais = listaEstadosFinais;
        this.listaTransicoes = listaTransicoes;
    }
        
    public void setEstadoInicial(String e) {
        this.estadoInicial = e;
    }
    
    public void adicionarEstadoFinal(String e) {
        this.listaEstadosFinais.add(e); 
    }
    
    public void adicionarTransicao(String o, char l, String d) {
        listaTransicoes.add(new Transicao(o, l, d));
    }

    public boolean processar(String palavra) {
        String estadoAtual = estadoInicial;
        
        
        for (char letra : palavra.toCharArray()) {
            String proximo = null;
            for (Transicao regra : listaTransicoes) {
                
                if (regra.getOrigem().equals(estadoAtual) && regra.getLetra() == letra) {
                    proximo = regra.getDestino();
                    break;
                }
            }
            if (proximo == null){ 
                return false; 
            }
            estadoAtual = proximo;
        }
        return listaEstadosFinais.contains(estadoAtual);
    }
}
