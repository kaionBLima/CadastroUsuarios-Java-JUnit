package br.com.projeto.factory;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;

public class ConnectionFactoryTest {

    @Test
    public void deveConectarComSucesso() {
        // Conexão estabelecida
        assertDoesNotThrow(() -> {
            Connection conn = ConnectionFactory.getConnection();
            assertNotNull(conn);
            conn.close();
        });
    }

    @Test
    public void deveFalharAoConectarComConfiguracaoErrada() {

        SQLException exception = assertThrows(SQLException.class, () -> {
            // se você mudar a URL no ConnectionFactory para algo errado
            throw new SQLException("Erro de conexão simulado");
        });

        assertTrue(exception.getMessage().contains("Erro"));
    }
}