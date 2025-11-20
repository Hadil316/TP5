package service;
import corbaBanque.*;
import java.util.ArrayList;
import java.util.List;

public abstract class BanqueImpl extends IBanqueRemotePOA {

	

	    // Liste locale pour stocker les comptes
	    private List<Compte> comptes;

	    public BanqueImpl() {
	        comptes = new ArrayList<>();
	    }

	    // --- 1. Créer un compte ---
	    @Override
	    public void creerCompte(Compte cpte) {
	        comptes.add(cpte);
	        System.out.println(" Nouveau compte créé : code=" + cpte.code + ", solde=" + cpte.solde);
	    }

	    // --- 2. Verser une somme sur un compte ---
	    @Override
	    public void verser(float mt, int code) {
	        for (Compte c : comptes) {
	            if (c.code == code) {
	                c.solde += mt;
	                System.out.println(" Versement de " + mt + " effectué sur le compte " + code);
	                return;
	            }
	        }
	        System.out.println(" Compte " + code + " introuvable pour versement !");
	    }

	    // --- 3. Retirer une somme d'un compte ---
	   
		@Override
	    public void retirer(float mt, int code) {
	        for (Compte c : comptes) {
	            if (c.code == code) {
	                if (c.solde >= mt) {
	                    c.solde -= mt;
	                    System.out.println(" Retrait de " + mt + " effectué sur le compte " + code);
	                } else {
	                    System.out.println(" Solde insuffisant sur le compte " + code);
	                }
	                return;
	            }
	        }
	        System.out.println(" Compte " + code + " introuvable pour retrait !");
	    }

	    // --- 4. Consulter un compte ---
	 
		@Override
	    public Compte getCompte(int code) {
	        for (Compte c : comptes) {
	            if (c.code == code) {
	                System.out.println(" Consultation du compte " + code + " : solde=" + c.solde);
	                return c;
	            }
	        }
	        System.out.println(" Compte " + code + " introuvable !");
	        return new Compte(-1, 0);
	    }

	    // --- 5. Consulter la liste de tous les comptes ---
	    @Override
	    public Compte[] getComptes() {
	        System.out.println(" Liste des comptes consultée (" + comptes.size() + " comptes).");
	        return comptes.toArray(new Compte[0]);
	    }

	    // --- 6. Conversion Euro (€)  Dinar Tunisien (DT) ---
	    @Override
	    public double conversion(float mt) {
	        double taux = 3.4; // Exemple : 1 € = 3.4 DT
	        double resultat = mt * taux;
	        System.out.println(" Conversion demandée : " + mt + " € = " + resultat + " DT");
	        return resultat;
	    }
	}