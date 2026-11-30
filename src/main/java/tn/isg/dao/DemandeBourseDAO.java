package tn.isg.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import tn.isg.bourse.model.CandidatBourse;
import tn.isg.models.StatistiquesBourseBean;
import tn.isg.utils.DBConnection;

public class DemandeBourseDAO {

    public boolean enregistrerDemande(CandidatBourse c) {
        String sql = "INSERT INTO DemandesBourse (cin, nom, prenom, moyenne, revenu_parental, enfants_charge, est_eligible, montant_bourse) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, c.getCin());
                ps.setString(2, c.getNom());
                ps.setString(3, c.getPrenom());
                ps.setDouble(4, c.getMoyenne());
                ps.setDouble(5, c.getRevenuParental());
                ps.setInt(6, c.getPointsIndice());
                ps.setBoolean(7, c.isEstEligible());
                ps.setDouble(8, c.getMontantBourse());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<CandidatBourse> listerToutes() {
        List<CandidatBourse> liste = new ArrayList<>();
        String sql = "SELECT * FROM DemandesBourse ORDER BY date_demande DESC";
        try {
            Connection conn = DBConnection.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CandidatBourse c = new CandidatBourse();
                    c.setIdDemande(rs.getInt("id_demande"));
                    c.setCin(rs.getString("cin"));
                    c.setNom(rs.getString("nom"));
                    c.setPrenom(rs.getString("prenom"));
                    c.setMoyenne(rs.getDouble("moyenne"));
                    c.setRevenuParental(rs.getDouble("revenu_parental"));
                    c.setPointsIndice(rs.getInt("enfants_charge"));
                    c.setEstEligible(rs.getBoolean("est_eligible"));
                    c.setMontantBourse(rs.getDouble("montant_bourse"));
                    c.setDateDemande(rs.getTimestamp("date_demande"));
                    liste.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public StatistiquesBourseBean obtenirStatistiques() {
        StatistiquesBourseBean stats = new StatistiquesBourseBean();
        String sql = "SELECT COUNT(*) AS totalDemandes, " +
                "ISNULL(SUM(CASE WHEN est_eligible = 1 THEN 1 ELSE 0 END), 0) AS totalAccordees, " +
                "ISNULL(SUM(montant_bourse), 0) AS budgetTotal, " +
                "ISNULL(AVG(moyenne), 0) AS moyenneGenerale " +
                "FROM DemandesBourse";
        try {
            Connection conn = DBConnection.getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    stats.setTotalDemandes(rs.getInt("totalDemandes"));
                    stats.setTotalAccordees(rs.getInt("totalAccordees"));
                    stats.setBudgetTotal(rs.getDouble("budgetTotal"));
                    stats.setMoyenneGenerale(rs.getDouble("moyenneGenerale"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }
}