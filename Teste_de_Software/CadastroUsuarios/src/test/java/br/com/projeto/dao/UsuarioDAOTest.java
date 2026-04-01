/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.projeto.dao;

/**
 *
 * @author kaion.lima
 */
import br.com.projeto.model.Usuario;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class UsuarioDAOTest {

    @Test
    public void deveChamarInsertNoBanco() throws SQLException {
        // Configuração (Mocks)
        Connection mockConn = mock(Connection.class);
        PreparedStatement mockStmt = mock(PreparedStatement.class);

        when(mockConn.prepareStatement(anyString())).thenReturn(mockStmt);
        
        UsuarioDAO dao = new UsuarioDAO(mockConn);
        Usuario user = new Usuario(null, "Giva", "giva@teste.com");

        dao.salvar(user);

        // Verificação (O Mockito confere se o Java tentou rodar o SQL)
        verify(mockStmt, times(1)).execute();
        verify(mockStmt).setString(1, "Giva");
    }
}
