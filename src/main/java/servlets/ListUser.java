package servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;
import beans.Utilisateur;
import service.UserService;

@WebServlet("/list")
public class ListUser extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UserService service = new UserService();
        List<Utilisateur> utilisateurs = service.getAllUsers(); // à ajouter dans UserService
        request.setAttribute("utilisateurs", utilisateurs);

        request.getRequestDispatcher("/WEB-INF/list.jsp").forward(request, response);
    }
}