package servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import service.UserService;
import web.forms.UpdateUserForm;
import java.util.Map;
import java.util.HashMap;

@WebServlet("/update")
public class UpdateUser extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/list");
            return;
        }

        int id = Integer.parseInt(idParam);
        UserService service = new UserService();
        request.setAttribute("utilisateur", service.getById(id));
        request.getRequestDispatcher("/WEB-INF/update.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/list");
            return;
        }

        int id = Integer.parseInt(idParam);
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        String passwordConfirm = request.getParameter("passwordConfirm");

        UpdateUserForm form = new UpdateUserForm();
        UserService service = new UserService();

        Map<String, String> erreurs = new HashMap<>();

        // Validation des champs + confirmation mot de passe
        if (!form.valider(nom, prenom, login, password, passwordConfirm)) {
            erreurs.putAll(form.getErreurs());
        } else {
            // Vérifie si le login existe déjà (hors l'utilisateur courant)
            if (!service.update(id, nom, prenom, login, password)) {
                erreurs.put("login", "Ce login existe déjà ou les champs sont invalides");
            }
        }

        if (!erreurs.isEmpty()) {
            request.setAttribute("erreurs", erreurs);
            request.setAttribute("utilisateur", service.getById(id));
            request.getRequestDispatcher("/WEB-INF/update.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/list");
        }
    }
}