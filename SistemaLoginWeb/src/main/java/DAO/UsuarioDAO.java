package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Usuario;
import util.Conexao;

public class UsuarioDAO {
    public void cadastrarUsuario(Usuario usuario){
        Connection con = Conexao.conectar();
        try {
            PreparedStatement ps = con.prepareStatement("INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)");
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());

            ps.executeUpdate();
            System.out.println("Usuario Cadastrado com Sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
