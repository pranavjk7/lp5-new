import java.rmi.*;

public class AddClient {
	
	public static void main(String args[]) {
		
		try {
		
			String url = "rmi://" + args[0] + "/AddServer";
			
			AddServerIntf obj = (AddServerIntf) Naming.lookup(url);
			
			double d1 = Double.valueOf(args[1]);
			double d2 = Double.valueOf(args[2]);
			
			double ans = obj.multiply(d1, d2);
			
			System.out.println("Multiplication = " + ans);
			
			
		} catch(Exception e) {
		
			System.out.println(e);
		
		}
	}
}
