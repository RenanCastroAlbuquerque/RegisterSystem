package servlet;

import DAO.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Usuario;
import jakarta.servlet.annotation.WebServlet;
import org.mindrot.jbcrypt.BCrypt;
import DAO.UsuarioDAO;

import java.io.IOException;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");
        String confirmarSenha = request.getParameter("confirmarSenha");

        if (nome == null || nome.isEmpty()){
            response.getWriter().println("Obrigatorio digitar seu nome para continuar");
            return;
        }else if(email == null || email.isEmpty()){
            response.getWriter().println("Obrigatorio digitar o seu email para continuar");
            return;
        } else if(!email.contains("@")) {
            response.getWriter().println("Email invalido");
            return;
        }

        if(senha.length() < 8){
            response.getWriter().println("A senha deve conter mais de 8 digitos");
            return;
        }

        if(!senha.equals(confirmarSenha)){
            response.getWriter().println("A senha deve ser igual ao confirmar senha");
            return;
        }

        String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());


        Usuario usuario = new Usuario(nome, email, senhaHash);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        usuarioDAO.cadastrarUsuario(usuario);
        response.sendRedirect("sucesso.html");
    }
}