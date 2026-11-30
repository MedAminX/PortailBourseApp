CREATE DATABASE isg_bourse_db;
GO
USE isg_bourse_db;
GO
CREATE TABLE DemandesBourse (
    id_demande INT IDENTITY(1,1) PRIMARY KEY,
    cin VARCHAR(20) NOT NULL UNIQUE,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    moyenne DECIMAL(4,2) NOT NULL,
    revenu_parental DECIMAL(10,2) NOT NULL,
    enfants_charge INT NOT NULL,
    est_eligible BIT NOT NULL,
    montant_bourse DECIMAL(10,2) NOT NULL,
    date_demande DATETIME DEFAULT GETDATE()
);
GO