/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.projeto.dao;

/**
 *
 * @author kaion.lima
 */
import br.com.projeto.factory.ConnectionFactory;
import br.com.projeto.model.Usuario;
import org.junit.jupiter.api.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioDAOIT {

    private Connection connection;
    private UsuarioDAO dao;

    @BeforeEach
    public void setup() throws SQLException {
        this.connection = ConnectionFactory.getConnection();
        this.dao = new UsuarioDAO(connection);

        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM usuarios")) {
            stmt.execute();
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    @Test
    @DisplayName("Teste de Integração: Deve salvar um usuário com sucesso")
    public void deveGravarUsuarioNoBancoReal() throws SQLException {
        // Cenário: Dados válidos
        Usuario usuario = new Usuario(null, "Teste Integracao", "sucesso@teste.com");

        // Execução e Verificação
        assertDoesNotThrow(() -> {
            dao.salvar(usuario);
        });

        System.out.println("✅ Usuário gravado com sucesso na tabela 'usuarios'.");
    }

    @Test
    @DisplayName("Teste de Integração: Deve falhar ao tentar e-mail duplicado")
    public void deveFalharAoDuplicarEmail() throws SQLException {
        // Cenário: Dois usuários com o mesmo e-mail
        Usuario usuario1 = new Usuario(null, "Primeiro", "duplicado@teste.com");
        Usuario usuario2 = new Usuario(null, "Segundo", "duplicado@teste.com");

        // Salva o primeiro
        dao.salvar(usuario1);

        // A segunda tentativa deve lançar SQLException por causa do UNIQUE no SQL
        assertThrows(SQLException.class, () -> {
            dao.salvar(usuario2);
        });

        System.out.println("O banco bloqueou o e-mail duplicado corretamente.");
    }
}