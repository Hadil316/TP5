package service;

import java.util.ArrayList;
import java.util.List;

import org.omg.CORBA.Context;
import org.omg.CORBA.ContextList;
import org.omg.CORBA.DefinitionKind;
import org.omg.CORBA.DomainManager;
import org.omg.CORBA.ExceptionList;
import org.omg.CORBA.NVList;
import org.omg.CORBA.NamedValue;
import org.omg.CORBA.Object;
import org.omg.CORBA.Policy;
import org.omg.CORBA.Request;
import org.omg.CORBA.SetOverrideType;
import org.omg.CORBA.TypeCode;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;
import corbaBanque.tabComptesHelper;

public class BanqueImpl extends IBanqueRemotePOA {

    private List<Compte> comptes = new ArrayList<>();

    // Créer un compte avec une somme initiale
    @Override
	
    public void creerCompte(Compte cpte) {
        comptes.add(cpte);
        System.out.println("Compte créé : code = " + cpte.code + ", solde = " + cpte.solde);
    }

    // Verser une somme sur un compte donné
    @Override
	
    public void verser(float mt, long code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                c.solde += mt;
                System.out.println("Versement de " + mt + " sur le compte " + code);
                return;
            }
        }
        System.out.println("Compte non trouvé pour versement : " + code);
    }

    // Retirer une somme d’un compte donné
    @Override
    public void retirer(float mt, long code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                if (c.solde >= mt) {
                    c.solde -= mt;
                    System.out.println("Retrait de " + mt + " du compte " + code);
                } else {
                    System.out.println("Solde insuffisant pour le compte " + code);
                }
                return;
            }
        }
        System.out.println("Compte non trouvé pour retrait : " + code);
    }

    // Retourner un compte par son code
    @Override

    public Compte getCompte(long code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                return c;
            }
        }
        System.out.println("Compte non trouvé : " + code);
        return null;
    }

  

    // Conversion Euro vers Dinar Tunisien (taux fixe 3.3)
    @Override
    public double conversion(float mt) {
        return mt * 3.3;
    }

	@Override
	public TypeCode type() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DefinitionKind def_kind() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean _is_equivalent(Object other) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int _hash(int maximum) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Object _duplicate() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void _release() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Request _request(String operation) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result,
			ExceptionList exclist, ContextList ctxlist) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Policy _get_policy(int policy_type) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public DomainManager[] _get_domain_managers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override

	public Object _set_policy_override(Policy[] policies, SetOverrideType set_add) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public tabComptesHelper getComptes() {
		// TODO Auto-generated method stub
		return null;
	}
}



