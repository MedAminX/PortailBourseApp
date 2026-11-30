package tn.isg.bourse.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import tn.isg.bourse.model.CandidatBourse;
import tn.isg.dao.DemandeBourseDAO;
import tn.isg.models.StatistiquesBourseBean;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DemandeBourseDAO dao = new DemandeBourseDAO();
        StatistiquesBourseBean stats = dao.obtenirStatistiques();
        List<CandidatBourse> listeDemandes = dao.listerToutes();

        request.setAttribute("stats", stats);
        request.setAttribute("listeDemandes", listeDemandes);

        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}