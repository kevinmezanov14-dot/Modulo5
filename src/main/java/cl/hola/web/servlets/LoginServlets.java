package cl.hola.web.servlets;

import cl.hola.web.dao.UsuarioDAO;
import cl.hola.web.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet("/login")
public class LoginServlets extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("emailSession") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }

        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("error", "Debe ingresar credenciales válidas");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            request.setAttribute("error", "Formato de email inválido");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // 🔥 AHORA usamos DAO (base de datos real)
        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.obtenerPorLogin(email, password);

        if (usuario == null) {
            request.setAttribute("error", "Credenciales incorrectas");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // ✅ crear sesión real desde BD
        HttpSession session = request.getSession();
        session.setAttribute("emailSession", usuario.getEmail());
        session.setAttribute("usuario", usuario.getNick());
        session.setAttribute("edad", usuario.getEdad());

        session.setMaxInactiveInterval(1800);

        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}