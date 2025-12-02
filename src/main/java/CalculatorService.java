import java.util.ResourceBundle;

public class UserValidation {
			public boolean check(String inSname,String inPSW)
			{
				ResourceBundle rb=ResourceBundle.getBundle("config");
				String sname=rb.getString("sname");
				String psw=rb.getString("psw");
				if(inSname.equalsIgnoreCase(sname) && inPSW.equals(psw))
					return true;
				else
					return false;
			}
}
