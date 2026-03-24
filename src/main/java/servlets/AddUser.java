package servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import service.UserService;
import web.forms.AddUserForm;
import java.util.Map;
import java.util.HashMap;

@WebServlet("/add")
public class AddUser extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        String passwordConfirm = request.getParameter("passwordConfirm");

        AddUserForm form = new AddUserForm();
        UserService service = new UserService();

        Map<String, String> erreurs = new HashMap<>();

        // Validation des champs + confirmation mot de passe
        if (!form.valider(nom, prenom, login, password, passwordConfirm)) {
            erreurs.putAll(form.getErreurs());
        } else {
            // Vérifie si le login existe déjà
            if (!service.add(nom, prenom, login, password)) {
                erreurs.put("login", "Ce login existe déjà ou les champs sont invalides");
            }
        }

        if (!erreurs.isEmpty()) {
            request.setAttribute("erreurs", erreurs);
            request.getRequestDispatcher("/WEB-INF/add.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/list");
        }
    }
}