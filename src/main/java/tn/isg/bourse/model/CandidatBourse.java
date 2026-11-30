package tn.isg.bourse.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class CandidatBourse implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idDemande;
    private String cin;
    private String nom;
    private String prenom;
    private double moyenne;
    private double revenuParental;
    private int pointsIndice;
    private boolean estEligible;
    private double montantBourse;
    private Timestamp dateDemande;

    public CandidatBourse() {
    }

    public int getIdDemande() {
        return idDemande;
    }

    public void setIdDemande(int idDemande) {
        this.idDemande = idDemande;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
        calculerEligibilite();
    }

    public double getRevenuParental() {
        return revenuParental;
    }

    public void setRevenuParental(double revenuParental) {
        this.revenuParental = revenuParental;
        calculerEligibilite();
    }

    public int getPointsIndice() {
        return pointsIndice;
    }

    public void setPointsIndice(int pointsIndice) {
        this.pointsIndice = pointsIndice;
    }

    public boolean isEstEligible() {
        return estEligible;
    }

    public void setEstEligible(boolean estEligible) {
        this.estEligible = estEligible;
    }

    public double getMontantBourse() {
        return montantBourse;
    }

    public void setMontantBourse(double montantBourse) {
        this.montantBourse = montantBourse;
    }

    public Timestamp getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(Timestamp dateDemande) {
        this.dateDemande = dateDemande;
    }

    public void calculerEligibilite() {
        if (this.moyenne >= 12.0 && this.revenuParental <= 12000.0) {
            this.estEligible = true;
            this.montantBourse = 1200.0;
        } else if (this.moyenne >= 10.0 && this.revenuParental <= 18000.0) {
            this.estEligible = true;
            this.montantBourse = 600.0;
        } else {
            this.estEligible = false;
            this.montantBourse = 0.0;
        }
    }

    public String calculateDecisionBourse() {
        if (this.moyenne >= 12.0 && this.revenuParental <= 12000.0) {
            return "Bourse Complète Accordée (Taux Plein)";
        } else if (this.moyenne >= 10.0 && this.revenuParental <= 18000.0) {
            return "Demi-Bourse Accordée (Taux Partiel)";
        } else {
            return "Candidature Non Éligible (Critères non atteints)";
        }
    }

    public String getDecisionBourse() {
        return calculateDecisionBourse();
    }
}