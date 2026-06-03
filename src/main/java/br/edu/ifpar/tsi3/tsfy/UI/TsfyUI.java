/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.UI;

import br.edu.ifpar.tsi3.tsfy.UI.fachada.FachadaFrontend;
import br.edu.ifpar.tsi3.tsfy.dominio.Usuario;
import br.edu.ifpar.tsi3.tsfy.dominio.Playlist;
import br.edu.ifpar.tsi3.tsfy.dominio.Musica;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Interface gráfica do Tsfy
 * @author 1071759
 */
public class TsfyUI {

    private final Scanner sc = new Scanner(System.in);
    private FachadaFrontend fachada = new FachadaFrontend();
    private Usuario usuarioLogado = null;
    
    public void rodar() {
        int op;
        
        // Menu de Login
        do {
            menuDeLogin();
            op = Integer.parseInt(sc.nextLine());
            
            if (op == 0) {
                System.out.println("Saindo do sistema. Até logo!");
                return;
            }
            
            switch (op) {
                case 1:
                    criarNovoUsuario();
                    break;
                case 2:
                    if (autenticar()) {
                        menuPrincipal();
                    }
                    break;
                case 3:
                    listarTodasAsMusicas();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (true);
    }
    
    // ==================== MENUS ====================
    
    private void menuDeLogin() {
        System.out.println("\n------ Menu de Login ------");
        System.out.println("1 - Criar novo usuário");
        System.out.println("2 - Autenticar");
        System.out.println("3 - Listar músicas");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void menuPrincipal() {
        int op;
        
        System.out.println("\n========== Bem-vindo, " + usuarioLogado.getNome() + "! ==========");
        
        do {
            System.out.println("\n------ Menu Principal ------");
            System.out.println("1 - Gerenciar Músicas");
            System.out.println("2 - Gerenciar Playlists");
            System.out.println("0 - Logout");
            System.out.print("Escolha uma opção: ");
            
            op = Integer.parseInt(sc.nextLine());
            
            if (op == 0) {
                System.out.println("Logout realizado com sucesso!");
                usuarioLogado = null;
                break;
            }
            
            switch (op) {
                case 1:
                    menuMusicas();
                    break;
                case 2:
                    menuPlaylists();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (true);
    }
    
    private void menuMusicas() {
        int op;
        
        do {
            System.out.println("\n------ Menu de Músicas ------");
            System.out.println("1 - Criar música");
            System.out.println("2 - Editar música");
            System.out.println("3 - Listar músicas");
            System.out.println("4 - Buscar música por ID");
            System.out.println("5 - Remover música");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            
            op = Integer.parseInt(sc.nextLine());
            
            if (op == 0) break;
            
            switch (op) {
                case 1:
                    criarMusica();
                    break;
                case 2:
                    editarMusica();
                    break;
                case 3:
                    listarTodasAsMusicas();
                    break;
                case 4:
                    buscarMusicaPorID();
                    break;   
                case 5:
                    removerMusica();
                    break;  
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (true);
    }
    
    private void menuPlaylists() {
        int op;
        
        do {
            System.out.println("\n------ Menu de Playlists ------");
            System.out.println("1 - Criar playlist");
            System.out.println("2 - Editar playlist");
            System.out.println("3 - Listar minhas playlists");
            System.out.println("4 - Adicionar música a playlist");
            System.out.println("5 - Remover música da playlist");
            System.out.println("6 - Listar músicas da playlist");
            System.out.println("7 - Remover playlist");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            
            op = Integer.parseInt(sc.nextLine());
            
            if (op == 0) break;
            
            switch (op) {
                case 1:
                    criarPlaylist();
                    break;
                case 2:
                    editarPlaylist();
                    break;
                case 3:
                    listarMinhasPlaylists();
                    break;
                case 4:
                    adicionarMusicaPlaylist();
                    break;
                case 5:
                    removerMusicaPlaylist();
                    break;
                case 6:
                    listarMusicasPlaylist();
                    break;
                case 7:
                    removerPlaylist();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (true);
    }

    // ==================== OPERAÇÕES DE USUÁRIO ====================
    
    private void criarNovoUsuario() {
        System.out.println("\n--- Criar Novo Usuário ---");
        System.out.print("Informe seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Informe seu CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Informe sua senha: ");
        String senha = sc.nextLine();
        
        if (fachada.registrarUsuario(cpf, nome, senha)) {
            System.out.println("✓ Usuário criado com sucesso!");
        } else {
            System.out.println("✗ Erro: CPF já cadastrado!");
        }
    }

    private boolean autenticar() {
        System.out.println("\n--- Autenticação ---");
        System.out.print("Informe seu CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Informe sua senha: ");
        String senha = sc.nextLine();
        
        usuarioLogado = fachada.autenticar(cpf, senha);
        if (usuarioLogado != null) {
            System.out.println("✓ Autenticado com sucesso!");
            return true;
        } else {
            System.out.println("✗ CPF ou senha inválidos!");
            return false;
        }
    }

    // ==================== OPERAÇÕES DE MÚSICA ====================
    
    private void criarMusica() {
        System.out.println("\n--- Criar Música ---");
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Compositor: ");
        String compositor = sc.nextLine();
        System.out.print("Intérprete: ");
        String interprete = sc.nextLine();
        System.out.print("Duração (em minutos): ");
        Double duracao = Double.parseDouble(sc.nextLine());
        
        if (fachada.registrarMusica(titulo, compositor, interprete, duracao)) {
            System.out.println("✓ Música adicionada com sucesso!");
        } else {
            System.out.println("✗ Erro: Música já existe!");
        }
    }

    private void editarMusica() {
        listarTodasAsMusicas();
        
        System.out.print("\nInforme o ID da música a editar: ");
        int id = Integer.parseInt(sc.nextLine());
        
        Musica musica = fachada.buscarMusicaPorIndice(id);
        if (musica == null) {
            System.out.println("✗ Música não encontrada!");
            return;
        }
        
        System.out.println("\n--- Editar Música ---");
        System.out.print("Novo título (atual: " + musica.getTitulo() + "): ");
        String titulo = sc.nextLine();
        System.out.print("Novo compositor (atual: " + musica.getCompositor() + "): ");
        String compositor = sc.nextLine();
        System.out.print("Novo intérprete (atual: " + musica.getInterprete() + "): ");
        String interprete = sc.nextLine();
        System.out.print("Nova duração (atual: " + musica.getDuracao() + "): ");
        Double duracao = Double.parseDouble(sc.nextLine());
        
        if (fachada.editarMusica(id, titulo, compositor, interprete, duracao)) {
            System.out.println("✓ Música editada com sucesso!");
        }
    }

    private void listarTodasAsMusicas() {
        ArrayList<Musica> musicas = fachada.listarTodasMusicas();
        
        if (musicas.isEmpty()) {
            System.out.println("\nNenhuma música cadastrada.");
            return;
        }
        
        System.out.println("\n========== Todas as Músicas ==========");
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            System.out.printf("[%d] %s - %s (%s) - %.2f min%n", i, m.getTitulo(), m.getInterprete(), m.getCompositor(), m.getDuracao());
        }
    }

    private void buscarMusicaPorID() {
        listarTodasAsMusicas();
        
        System.out.print("\nInforme o ID da música: ");
        int id = Integer.parseInt(sc.nextLine());
        
        Musica musica = fachada.buscarMusicaPorIndice(id);
        if (musica != null) {
            System.out.println("\n========== Detalhes da Música ==========");
            System.out.println("Título: " + musica.getTitulo());
            System.out.println("Compositor: " + musica.getCompositor());
            System.out.println("Intérprete: " + musica.getInterprete());
            System.out.println("Duração: " + musica.getDuracao() + " minutos");
        } else {
            System.out.println("✗ Música não encontrada!");
        }
    }

    private void removerMusica() {
        listarTodasAsMusicas();
        
        System.out.print("\nInforme o ID da música a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        
        if (fachada.removerMusica(id)) {
            System.out.println("✓ Música removida com sucesso!");
        } else {
            System.out.println("✗ Música não encontrada!");
        }
    }

    // ==================== OPERAÇÕES DE PLAYLIST ====================
    
    private void criarPlaylist() {
        System.out.println("\n--- Criar Playlist ---");
        System.out.print("Nome da playlist: ");
        String nome = sc.nextLine();
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();
        
        if (fachada.criarPlaylist(usuarioLogado, nome, descricao)) {
            System.out.println("✓ Playlist criada com sucesso!");
        } else {
            System.out.println("✗ Erro: Playlist já existe!");
        }
    }
    
    private void editarPlaylist() {
        listarMinhasPlaylists();
        
        System.out.print("\nInforme o ID da playlist a editar: ");
        int id = Integer.parseInt(sc.nextLine());
        
        Playlist playlist = fachada.buscarPlaylistPorId(id);
        if (playlist == null) {
            System.out.println("✗ Playlist não encontrada!");
            return;
        }
        
        System.out.print("Novo nome (atual: " + playlist.getNome() + "): ");
        String novoNome = sc.nextLine();
        System.out.print("Nova descrição (atual: " + playlist.getDescricao() + "): ");
        String novaDescricao = sc.nextLine();
        
        if (fachada.editarPlaylist(playlist.getId(), usuarioLogado, novoNome, novaDescricao)) {
            System.out.println("✓ Playlist editada com sucesso!");
        }
    }
    
    private void listarMinhasPlaylists() {
        Playlist[] playlists = fachada.listarPlaylistsDoUsuario(usuarioLogado);
        
        if (playlists.length == 0) {
            System.out.println("\nVocê não tem playlists criadas.");
            return;
        }
        
        System.out.println("\n========== Minhas Playlists ==========");
        for (int i = 0; i < playlists.length; i++) {
            Playlist p = playlists[i];
            System.out.printf("[%d] %s - %s (%d músicas)%n", p.getId(), p.getNome(), p.getDescricao(), p.getMusicas().size());
        }
    }
    
    private void adicionarMusicaPlaylist() {
        listarMinhasPlaylists();
        
        System.out.print("\nInforme o ID da playlist: ");
        int playlistId = Integer.parseInt(sc.nextLine());
        
        Playlist playlist = fachada.buscarPlaylistPorId(playlistId);
        if (playlist == null) {
            System.out.println("✗ Playlist não encontrada!");
            return;
        }
        
        listarTodasAsMusicas();
        
        System.out.print("\nInforme o ID da música: ");
        int musicId = Integer.parseInt(sc.nextLine());
        
        Musica musica = fachada.buscarMusicaPorIndice(musicId);
        if (musica == null) {
            System.out.println("✗ Música não encontrada!");
            return;
        }
        
        if (fachada.adicionarMusicaPlaylist(playlist.getId(), usuarioLogado, musica)) {
            System.out.println("✓ Música adicionada à playlist!");
        }
    }
    
    private void removerMusicaPlaylist() {
        listarMinhasPlaylists();
        
        System.out.print("\nInforme o ID da playlist: ");
        int playlistId = Integer.parseInt(sc.nextLine());
        
        ArrayList<Musica> musicas = fachada.listarMusicasPlaylist(playlistId);
        if (musicas.isEmpty()) {
            System.out.println("✗ Playlist vazia ou não encontrada!");
            return;
        }
        
        System.out.println("\nMúsicas da playlist:");
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            System.out.printf("[%d] %s - %s%n", i, m.getTitulo(), m.getInterprete());
        }
        
        System.out.print("\nInforme o ID da música a remover: ");
        int musicIndex = Integer.parseInt(sc.nextLine());
        
        if (fachada.removerMusicaPlaylist(playlistId, usuarioLogado, musicIndex)) {
            System.out.println("✓ Música removida da playlist!");
        }
    }
    
    private void listarMusicasPlaylist() {
        listarMinhasPlaylists();
        
        System.out.print("\nInforme o ID da playlist: ");
        int id = Integer.parseInt(sc.nextLine());
        
        ArrayList<Musica> musicas = fachada.listarMusicasPlaylist(id);
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia ou não encontrada.");
            return;
        }
        
        System.out.println("\n========== Músicas da Playlist ==========");
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            System.out.printf("[%d] %s - %s (%.2f min)%n", i, m.getTitulo(), m.getInterprete(), m.getDuracao());
        }
    }
    
    private void removerPlaylist() {
        listarMinhasPlaylists();
        
        System.out.print("\nInforme o ID da playlist a remover: ");
        int id = Integer.parseInt(sc.nextLine());
        
        if (fachada.removerPlaylist(id, usuarioLogado)) {
            System.out.println("✓ Playlist removida com sucesso!");
        } else {
            System.out.println("✗ Playlist não encontrada!");
        }
    }
    
}
