package corbaServer;

import corbaBanque.IBanqueRemotePOA;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.BanqueImpl;

public class BanqueServer {

    public static void main(String[] args) {
        try {
            // Initialisation de l'ORB
            ORB orb = ORB.init(args, null);

            // Récupération du RootPOA et activation du POAManager
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // Création du servant
            BanqueImpl banqueImpl = new BanqueImpl();

            // Obtention de la référence CORBA pour le servant
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            corbaBanque.IBanqueRemote href = corbaBanque.IBanqueRemoteHelper.narrow(ref);

            // Récupération du Naming Service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Enregistrement de l'objet dans le Naming Service sous le nom "Banque"
            NameComponent path[] = ncRef.to_name("Banque");
            ncRef.rebind(path, href);

            System.out.println("Serveur CORBA 'Banque' prêt et en attente ...");

            // Attente des requêtes client
            orb.run();

        } catch (Exception e) {
            System.err.println("Erreur dans le serveur : " + e);
            e.printStackTrace(System.out);
        }
    }
}

