/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.controladores;

import br.edu.ifpar.tsi3.tsfy.dominio.Playlist;
import br.edu.ifpar.tsi3.tsfy.dominio.Musica;
import br.edu.ifpar.tsi3.tsfy.dominio.Usuario;
import java.util.ArrayList;

/**
 *
 * @author 1071759
 */
public class PlaylistControlador {
    
    // Usando vetor puro (array) como requisitado
    private Playlist[] playlists = new Playlist[10];
    private int totalPlaylists = 0;
    private int nextId = 0;
    
    public boolean criarPlaylist(Usuario dono, String nome, String descricao) {
        // Verificar se playlist já existe
        if (buscarPlaylistPorNome(nome) != null) {
            return false;
        }
        
        // Redimensionar array se necessário
        if (totalPlaylists == playlists.length) {
            Playlist[] novoArray = new Playlist[playlists.length + 10];
            System.arraycopy(playlists, 0, novoArray, 0, playlists.length);
            playlists = novoArray;
        }
        
        Playlist novaPlaylist = new Playlist(dono, nome, descricao);
        novaPlaylist.setId(nextId++);
        playlists[totalPlaylists++] = novaPlaylist;
        return true;
    }
    
    public boolean editarPlaylist(int id, Usuario usuario, String novoNome, String novaDescricao) {
        Playlist playlist = buscarPlaylistPorId(id);
        if (playlist != null && playlist.getDono().getCpf().equals(usuario.getCpf())) {
            playlist.setNome(novoNome);
            playlist.setDescricao(novaDescricao);
            return true;
        }
        return false;
    }
    
    public boolean removerPlaylist(int id, Usuario usuario) {
        for (int i = 0; i < totalPlaylists; i++) {
            if (playlists[i].getId() == id) {
                if (!playlists[i].getDono().getCpf().equals(usuario.getCpf())) {
                    return false;
                }
                // Deslocar elementos
                for (int j = i; j < totalPlaylists - 1; j++) {
                    playlists[j] = playlists[j + 1];
                }
                totalPlaylists--;
                playlists[totalPlaylists] = null;
                return true;
            }
        }
        return false;
    }
    
    public Playlist buscarPlaylistPorNome(String nome) {
        for (int i = 0; i < totalPlaylists; i++) {
            if (playlists[i].getNome().equals(nome)) {
                return playlists[i];
            }
        }
        return null;
    }

    public Playlist buscarPlaylistPorId(int id) {
        for (int i = 0; i < totalPlaylists; i++) {
            if (playlists[i].getId() == id) {
                return playlists[i];
            }
        }
        return null;
    }
    
    public boolean adicionarMusicaPlaylist(int idPlaylist, Usuario usuario, Musica musica) {
        Playlist playlist = buscarPlaylistPorId(idPlaylist);
        if (playlist != null && playlist.getDono().getCpf().equals(usuario.getCpf())) {
            playlist.getMusicas().add(musica);
            return true;
        }
        return false;
    }
    
    public boolean removerMusicaPlaylist(int idPlaylist, Usuario usuario, int indicoMusica) {
        Playlist playlist = buscarPlaylistPorId(idPlaylist);
        if (playlist != null && playlist.getDono().getCpf().equals(usuario.getCpf())
                && indicoMusica >= 0 && indicoMusica < playlist.getMusicas().size()) {
            playlist.getMusicas().remove(indicoMusica);
            return true;
        }
        return false;
    }
    
    public ArrayList<Musica> listarMusicasPlaylist(int idPlaylist) {
        Playlist playlist = buscarPlaylistPorId(idPlaylist);
        if (playlist != null) {
            return playlist.getMusicas();
        }
        return new ArrayList<>();
    }
    
    public Playlist[] listarPlaylistsDoUsuario(Usuario usuario) {
        Playlist[] playlistsUsuario = new Playlist[totalPlaylists];
        int contador = 0;
        
        for (int i = 0; i < totalPlaylists; i++) {
            if (playlists[i].getDono().getCpf().equals(usuario.getCpf())) {
                playlistsUsuario[contador++] = playlists[i];
            }
        }
        
        // Retornar apenas as playlists encontradas
        Playlist[] resultado = new Playlist[contador];
        System.arraycopy(playlistsUsuario, 0, resultado, 0, contador);
        return resultado;
    }
    
}
