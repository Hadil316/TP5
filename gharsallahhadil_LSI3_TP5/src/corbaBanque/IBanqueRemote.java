package corbaBanque;

import org.omg.CORBA.IDLTypeOperations;
import org.omg.CORBA.Object;
import org.omg.CORBA.Policy;
import org.omg.CORBA.SetOverrideType;

public interface IBanqueRemote extends IDLTypeOperations, org.omg.CORBA.Object, org.omg.CORBA.portable.IDLEntity 
{

	Compte getCompte(long code);

	tabComptesHelper getComptes();

	void creerCompte(Compte cpte);

	void verser(float mt, long code);

	Object _set_policy_override(Policy[] policies, SetOverrideType set_add);
} // interface IBanqueRemote
