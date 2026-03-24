package service;

import beans.Utilisateur;
import java.util.List;
import DAO.UtilisateurDao;

public class UserService {

    
    private boolean loginExiste(String login, Integer idExclu) {
        List<Utilisateur> utilisateurs = UtilisateurDao.Lister();
        for (Utilisateur u : utilisateurs) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                if (idExclu == null || u.getId() != idExclu) {
                    return true; 
                }
            }
        }
        return false;
    }

    public boolean add(String nom, String prenom, String login, String password) {
        if (nom.length() < 2 || prenom.length() < 2 || login.length() < 4 || password.length() < 4) 
            return false;
        if (loginExiste(login, null)) return false; 

        Utilisateur u = new Utilisateur(0, nom, prenom, login, password);
        UtilisateurDao.ajouter(u);
        return true;
    }

    public boolean update(int id, String nom, String prenom, String login, String password) {
        if (nom.length() < 2 || prenom.length() < 2 || login.length() < 4 || password.length() < 4) 
            return false;

        if (loginExiste(login, id)) return false; 

        Utilisateur u = UtilisateurDao.getById(id);
        if (u == null) return false;
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setLogin(login);
        u.setPassword(password);
        UtilisateurDao.modifier(u);
        return true;
    }

    public boolean delete(int id) {
        UtilisateurDao.supprimer(id);
        return true;
    }

    public Utilisateur getById(int id) {
        return UtilisateurDao.getById(id);
    }

    public List<Utilisateur> getAllUsers() {
        return UtilisateurDao.Lister();
    }
}