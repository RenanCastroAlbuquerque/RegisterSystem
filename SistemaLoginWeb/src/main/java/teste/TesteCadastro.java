package teste;

import DAO.UsuarioDAO;
import model.Usuario;

import java.util.Scanner;

public class TesteCadastro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome completo: ");
        String nome = sc.nextLine();

        System.out.println("Digite seu email: ");
        String email = sc.nextLine();

        System.out.println("Digite sua senha: ");
        String senha = sc.nextLine();

        System.out.println("Confirme sua senha: ");
        String confirmarSenha = sc.nextLine();

        if (!senha.equals(confirmarSenha)){
            System.out.println("Você precisa confirmar sua senha igual no confirmar senha!");
            return;
        }

        Usuario user = new Usuario(nome, email, senha);
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        usuarioDAO.cadastrarUsuario(user);


        sc.close();
    }
}
