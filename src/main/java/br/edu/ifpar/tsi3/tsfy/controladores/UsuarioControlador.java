/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.controladores;

import br.edu.ifpar.tsi3.tsfy.dominio.Usuario;
import java.util.ArrayList;

/**
 *
 * @author 1071759
 */
public class UsuarioControlador {
    
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public boolean registrarUsuario(String cpf, String nome, String senha) {
        // Verificar se usuário já existe
        if (buscarPorCpf(cpf) != null) {
            return false; // Usuário já existe
        }
        
        Usuario novoUsuario = new Usuario(cpf, nome, senha);
        usuarios.add(novoUsuario);
        return true;
    }
    
    public Usuario autenticar(String cpf, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCpf().equals(cpf) && usuario.getSenha().equals(senha)) {
                return usuario;
            }
        }
        return null;
    }
    
    public Usuario buscarPorCpf(String cpf) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }
    
    public boolean editarUsuario(String cpf, String nome, String senha) {
        Usuario usuario = buscarPorCpf(cpf);
        if (usuario != null) {
            usuario.setNome(nome);
            usuario.setSenha(senha);
            return true;
        }
        return false;
    }
    
    public boolean removerUsuario(String cpf) {
        Usuario usuario = buscarPorCpf(cpf);
        if (usuario != null) {
            usuarios.remove(usuario);
            return true;
        }
        return false;
    }
    
    public ArrayList<Usuario> listarUsuarios() {
        return usuarios;
    }
    
}
