package web.forms;

import java.util.HashMap;
import java.util.Map;

public class UpdateUserForm {

    private Map<String, String> erreurs = new HashMap<>();

    public boolean valider(String nom, String prenom, String login, String password, String passwordConfirm) {
        erreurs.clear();

        if (nom == null || nom.trim().length() < 2)
            erreurs.put("nom", "Le nom doit contenir au moins 2 caractères");

        if (prenom == null || prenom.trim().length() < 2)
            erreurs.put("prenom", "Le prénom doit contenir au moins 2 caractères");

        if (login == null || login.trim().length() < 4)
            erreurs.put("login", "Le login doit contenir au moins 4 caractères");

        if (password == null || password.length() < 4)
            erreurs.put("password", "Le mot de passe doit contenir au moins 4 caractères");

        if (!password.equals(passwordConfirm))
            erreurs.put("passwordConfirm", "Les mots de passe ne correspondent pas");

        return erreurs.isEmpty();
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }
}