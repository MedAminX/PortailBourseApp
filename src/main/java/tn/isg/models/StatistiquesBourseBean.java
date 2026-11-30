package tn.isg.models;

import java.io.Serializable;

public class StatistiquesBourseBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private int totalDemandes;
    private int totalAccordees;
    private double budgetTotal;
    private double moyenneGenerale;

    public StatistiquesBourseBean() {
    }

    public int getTotalDemandes() {
        return totalDemandes;
    }

    public void setTotalDemandes(int totalDemandes) {
        this.totalDemandes = totalDemandes;
    }

    public int getTotalAccordees() {
        return totalAccordees;
    }

    public void setTotalAccordees(int totalAccordees) {
        this.totalAccordees = totalAccordees;
    }

    public double getBudgetTotal() {
        return budgetTotal;
    }

    public void setBudgetTotal(double budgetTotal) {
        this.budgetTotal = budgetTotal;
    }

    public double getMoyenneGenerale() {
        return moyenneGenerale;
    }

    public void setMoyenneGenerale(double moyenneGenerale) {
        this.moyenneGenerale = moyenneGenerale;
    }
}