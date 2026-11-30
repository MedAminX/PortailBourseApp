package tn.isg.bourse.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import tn.isg.bourse.model.CandidatBourse;
import tn.isg.dao.DemandeBourseDAO;

@WebServlet("/soumettreBourse")
public class SoumissionBourseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String cin = request.getParameter("cin");
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String moyenneStr = request.getParameter("moyenne");
        String revenuStr = request.getParameter("revenuParental");
        String pointsStr = request.getParameter("pointsIndice");

        if (cin == null || cin.trim().isEmpty() ||
                nom == null || nom.trim().isEmpty() ||
                prenom == null || prenom.trim().isEmpty() ||
                moyenneStr == null || moyenneStr.trim().isEmpty() ||
                revenuStr == null || revenuStr.trim().isEmpty() ||
                pointsStr == null || pointsStr.trim().isEmpty()) {

            request.setAttribute("erreur", "Tous les champs sont obligatoires.");
            request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
            return;
        }

        double moyenne;
        double revenuParental;
        int pointsIndice;

        try {
            moyenne = Double.parseDouble(moyenneStr.trim());
            revenuParental = Double.parseDouble(revenuStr.trim());
            pointsIndice = Integer.parseInt(pointsStr.trim());
        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "Format numérique invalide : veuillez saisir des nombres valides.");
            request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
            return;
        }

        if (moyenne < 0 || moyenne > 20) {
            request.setAttribute("erreur", "La moyenne générale doit être comprise entre 0 et 20.");
            request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
            return;
        }

        if (revenuParental < 0 || pointsIndice < 0) {
            request.setAttribute("erreur", "Le revenu parental et les points d'indice doivent être positifs ou nuls.");
            request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
            return;
        }

        CandidatBourse candidat = new CandidatBourse();
        candidat.setCin(cin.trim());
        candidat.setNom(nom.trim());
        candidat.setPrenom(prenom.trim());
        candidat.setMoyenne(moyenne);
        candidat.setRevenuParental(revenuParental);
        candidat.setPointsIndice(pointsIndice);
        candidat.calculerEligibilite();

        DemandeBourseDAO dao = new DemandeBourseDAO();
        boolean enregistre = dao.enregistrerDemande(candidat);

        if (!enregistre) {
            request.setAttribute("erreur", "Impossible d'enregistrer la demande (vérifiez la connexion BD ou si le CIN existe déjà).");
            request.getRequestDispatcher("saisieCandidat.jsp").forward(request, response);
            return;
        }

        request.setAttribute("candidatBean", candidat);
        request.getRequestDispatcher("resultat.jsp").forward(request, response);
    }
}