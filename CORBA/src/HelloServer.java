import HelloApp.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

class HelloServer {

	public static void main(String args[]) {

		try {

			ORB orb = ORB.init(args, null);

			POA rootpoa =
				POAHelper.narrow(
					orb.resolve_initial_references("RootPOA")
				);

			rootpoa.the_POAManager().activate();

			HelloImpl helloImpl = new HelloImpl();

			helloImpl.setORB(orb);

			org.omg.CORBA.Object ref =
				rootpoa.servant_to_reference(helloImpl);

			Hello href =
				HelloHelper.narrow(ref);

			org.omg.CORBA.Object objRef =
				orb.resolve_initial_references("NameService");

			NamingContextExt ncRef =
				NamingContextExtHelper.narrow(objRef);

			NameComponent path[] =
				ncRef.to_name("Hello");

			ncRef.rebind(path, href);

			System.out.println("HelloServer ready...");

			orb.run();

		} catch(Exception e) {

			System.out.println("ERROR: " + e);

			e.printStackTrace(System.out);
		}
	}
}


/*

javac HelloApp/*.java *.java
orbd -ORBInitialPort 1050&
java HelloServer -ORBInitialPort 1050 -ORBInitialHost localhost
java HelloClient -ORBInitialPort 1050 -ORBInitialHost localhost

*/