/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.controladores;

import br.edu.ifpar.tsi3.tsfy.dominio.Musica;
import java.util.ArrayList;

/**
 *
 * @author 1071759
 */
public class MusicaControlador {

    
    private ArrayList<Musica> todasAsMusicas = new ArrayList<>();
    
    
    public boolean registrarMusica(String titulo, String compositor, String interprete, Double duracao) {
        // Verificar se música já existe
        if (buscarMusicaPorTitulo(titulo) != null) {
            return false;
        }
        
        Musica novaMusica = new Musica(titulo, compositor, interprete, duracao);
        this.todasAsMusicas.add(novaMusica);
        return true;
    }
    
    public Musica buscarMusicaPorTitulo(String titulo) {
        for (Musica musica : todasAsMusicas) {
            if (musica.getTitulo().equalsIgnoreCase(titulo)) {
                return musica;
            }
        }
        return null;
    }
    
    public Musica buscarMusicaPorIndice(int indice) {
        if (indice >= 0 && indice < todasAsMusicas.size()) {
            return todasAsMusicas.get(indice);
        }
        return null;
    }
    
    public boolean editarMusica(int indice, String titulo, String compositor, String interprete, Double duracao) {
        Musica musica = buscarMusicaPorIndice(indice);
        if (musica != null) {
            musica.setTitulo(titulo);
            musica.setCompositor(compositor);
            musica.setInterprete(interprete);
            musica.setDuracao(duracao);
            return true;
        }
        return false;
    }
    
    public boolean removerMusica(int indice) {
        if (indice >= 0 && indice < todasAsMusicas.size()) {
            todasAsMusicas.remove(indice);
            return true;
        }
        return false;
    }
    
    public ArrayList<Musica> listarTodasMusicas() {
        return todasAsMusicas;
    }
    
    public int getTotalMusicas() {
        return todasAsMusicas.size();
    }
    
}
