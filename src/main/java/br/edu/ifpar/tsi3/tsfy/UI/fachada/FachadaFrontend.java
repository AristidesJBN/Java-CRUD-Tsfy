/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.UI.fachada;

import br.edu.ifpar.tsi3.tsfy.controladores.MusicaControlador;
import br.edu.ifpar.tsi3.tsfy.controladores.PlaylistControlador;
import br.edu.ifpar.tsi3.tsfy.controladores.UsuarioControlador;
import br.edu.ifpar.tsi3.tsfy.dominio.Usuario;
import br.edu.ifpar.tsi3.tsfy.dominio.Musica;
import br.edu.ifpar.tsi3.tsfy.dominio.Playlist;
import java.util.ArrayList;

/**
 * Fachada que centraliza todas as operações do sistema
 * @author 1071759
 */
public class FachadaFrontend {
    
    private MusicaControlador controladorDeMusica;
    private PlaylistControlador controladorDePlaylist;
    private UsuarioControlador controladorDeUsuario;
    
    public FachadaFrontend(){
        this.controladorDeMusica = new MusicaControlador();
        this.controladorDePlaylist = new PlaylistControlador();
        this.controladorDeUsuario = new UsuarioControlador();
    }

    // ==================== GETTERS ====================
    public MusicaControlador getControladorDeMusica() {
        return controladorDeMusica;
    }

    public PlaylistControlador getControladorDePlaylist() {
        return controladorDePlaylist;
    }

    public UsuarioControlador getControladorDeUsuario() {
        return controladorDeUsuario;
    }

    // ==================== SETTERS ====================
    public void setControladorDeMusica(MusicaControlador controladorDeMusica) {
        this.controladorDeMusica = controladorDeMusica;
    }

    public void setControladorDePlaylist(PlaylistControlador controladorDePlaylist) {
        this.controladorDePlaylist = controladorDePlaylist;
    }

    public void setControladorDeUsuario(UsuarioControlador controladorDeUsuario) {
        this.controladorDeUsuario = controladorDeUsuario;
    }

    // ==================== OPERAÇÕES DE MÚSICA ====================
    public boolean registrarMusica(String titulo, String compositor, String interprete, Double duracao) {
        return this.controladorDeMusica.registrarMusica(titulo, compositor, interprete, duracao);
    }
    
    public Musica buscarMusicaPorTitulo(String titulo) {
        return this.controladorDeMusica.buscarMusicaPorTitulo(titulo);
    }
    
    public Musica buscarMusicaPorIndice(int indice) {
        return this.controladorDeMusica.buscarMusicaPorIndice(indice);
    }
    
    public boolean editarMusica(int indice, String titulo, String compositor, String interprete, Double duracao) {
        return this.controladorDeMusica.editarMusica(indice, titulo, compositor, interprete, duracao);
    }
    
    public boolean removerMusica(int indice) {
        return this.controladorDeMusica.removerMusica(indice);
    }
    
    public ArrayList<Musica> listarTodasMusicas() {
        return this.controladorDeMusica.listarTodasMusicas();
    }
    
    public int getTotalMusicas() {
        return this.controladorDeMusica.getTotalMusicas();
    }

    // ==================== OPERAÇÕES DE USUÁRIO ====================
    public boolean registrarUsuario(String cpf, String nome, String senha) {
        return this.controladorDeUsuario.registrarUsuario(cpf, nome, senha);
    }
    
    public Usuario autenticar(String cpf, String senha) {
        return this.controladorDeUsuario.autenticar(cpf, senha);
    }
    
    public Usuario buscarUsuarioPorCpf(String cpf) {
        return this.controladorDeUsuario.buscarPorCpf(cpf);
    }
    
    public boolean editarUsuario(String cpf, String nome, String senha) {
        return this.controladorDeUsuario.editarUsuario(cpf, nome, senha);
    }
    
    public boolean removerUsuario(String cpf) {
        return this.controladorDeUsuario.removerUsuario(cpf);
    }
    
    public ArrayList<Usuario> listarUsuarios() {
        return this.controladorDeUsuario.listarUsuarios();
    }

    // ==================== OPERAÇÕES DE PLAYLIST ====================
    public boolean criarPlaylist(Usuario dono, String nome, String descricao) {
        return this.controladorDePlaylist.criarPlaylist(dono, nome, descricao);
    }
    
    public boolean editarPlaylist(int id, Usuario usuario, String novoNome, String novaDescricao) {
        return this.controladorDePlaylist.editarPlaylist(id, usuario, novoNome, novaDescricao);
    }
    
    public boolean removerPlaylist(int id, Usuario usuario) {
        return this.controladorDePlaylist.removerPlaylist(id, usuario);
    }
    
    public Playlist buscarPlaylistPorId(int id) {
        return this.controladorDePlaylist.buscarPlaylistPorId(id);
    }
    
    public boolean adicionarMusicaPlaylist(int idPlaylist, Usuario usuario, Musica musica) {
        return this.controladorDePlaylist.adicionarMusicaPlaylist(idPlaylist, usuario, musica);
    }
    
    public boolean removerMusicaPlaylist(int idPlaylist, Usuario usuario, int indicoMusica) {
        return this.controladorDePlaylist.removerMusicaPlaylist(idPlaylist, usuario, indicoMusica);
    }
    
    public ArrayList<Musica> listarMusicasPlaylist(int idPlaylist) {
        return this.controladorDePlaylist.listarMusicasPlaylist(idPlaylist);
    }
    
    public Playlist[] listarPlaylistsDoUsuario(Usuario usuario) {
        return this.controladorDePlaylist.listarPlaylistsDoUsuario(usuario);
    }
    
}
