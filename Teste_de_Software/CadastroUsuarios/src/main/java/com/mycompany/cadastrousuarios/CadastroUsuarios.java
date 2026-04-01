/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cadastrousuarios;

/**
 *
 * @author kaion.lima
 */
import br.com.projeto.dao.UsuarioDAO;
import br.com.projeto.factory.ConnectionFactory;
import br.com.projeto.model.Usuario;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner; // Import necessário para leitura do teclado

public class CadastroUsuarios {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("=== Cadastro de Novo Usuário ===");

        System.out.print("Digite o nome: ");
        String nome = leitor.nextLine();

        System.out.print("Digite o e-mail: ");
        String email = leitor.nextLine();

        Usuario novoUsuario = new Usuario(null, nome, email);

        try (Connection conn = ConnectionFactory.getConnection()) {
            UsuarioDAO dao = new UsuarioDAO(conn);
            dao.salvar(novoUsuario);

            System.out.println("\n------------------------------------");
            System.out.println("Usuário " + nome + " inserido com sucesso!");
            System.out.println("------------------------------------");

        } catch (SQLException e) {
            System.err.println("\nErro ao inserir usuário: " + e.getMessage());
        } finally {
            leitor.close();
        }
    }
}
