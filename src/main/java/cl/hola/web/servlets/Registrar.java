package cl.hola.web.servlets;

import cl.hola.web.dao.UsuarioDAO;
import cl.hola.web.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

@WebServlet("/Registrar")
public class Registrar extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    private static final int EDAD_MINIMA = 13;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/registro.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nick = request.getParameter("nick");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String fechaNac = request.getParameter("fechaNacimiento");

        if (nick == null || nick.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            fechaNac == null || fechaNac.trim().isEmpty()) {

            request.setAttribute("error", "Todos los campos son obligatorios");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            request.setAttribute("error", "Email inválido");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        LocalDate nacimiento;
        try {
            nacimiento = LocalDate.parse(fechaNac);
        } catch (Exception e) {
            request.setAttribute("error", "Fecha inválida");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        int edad = Period.between(nacimiento, LocalDate.now()).getYears();

        if (edad < EDAD_MINIMA) {
            request.setAttribute("error", "Debes tener al menos " + EDAD_MINIMA + " años");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.existeEmail(email)) {
            request.setAttribute("error", "El email ya está registrado");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        Usuario usuario = new Usuario(nick, email, password, edad, Date.valueOf(nacimiento));

        if (!dao.insertar(usuario)) {
            request.setAttribute("error", "Error al registrar usuario");
            request.getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("usuario", nick);
        session.setAttribute("emailSession", email);

        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}

