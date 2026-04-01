/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.projeto.factory;

/**
 *
 * @author kaion.lima
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/sistema_testes";
        String user = "kaion";
        String pass = "rootroot"; // No XAMPP geralmente é vazio
        return DriverManager.getConnection(url, user, pass);
    }
}
