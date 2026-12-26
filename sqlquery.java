import java.util.Scanner;
import java.sql.*;

// Works fine

class sqlquery
{
	static Scanner input = new Scanner(System.in);
	Connection c=null;
	Statement stmt=null;
	int dm1=0,dm2=0,dm3=0,dm4=0,dm5=0,dtot=0,dRoll=0;
	String dName="";
	sqlquery()
	{ 	
		try
		{
			Class.forName("org.sqlite.JDBC");
			c=DriverManager.getConnection("JDBC:sqlite:tabledb.db");
			stmt=c.createStatement();
			c.setAutoCommit(false);
		}
		catch (Exception e)
		{
			System.err.println(e.getClass().getName()+" "+e.getMessage());	
			System.exit(0);
		}
	}

	public void close() throws SQLException
	{
		stmt.close();
		c.close();	
	}
	public void selectMth() throws SQLException
	{
		int i_roll=0;
		String String_name="";
		
		ResultSet rs=stmt.executeQuery("SELECT * FROM stutable");
		while(rs.next()) //as long the record is there till the times it exexutes 
		{
			i_roll=rs.getInt("rollno");
			String_name=rs.getString("name");
			System.out.println(i_roll+"_"+String_name);
		
		}
		
	}
	public void selectWhere() throws SQLException
	{
		int total=0, i_roll=0, dm1 = 0 ;
		String String_name;
		System.out.print("Enter Mark _ m1 :");
		int sm1 =input.nextInt();
		
		String query = ("SELECT * FROM stutable WHERE m1 >= " + sm1 + " ; ");
		ResultSet rs=stmt.executeQuery(query);
		
		while(rs.next()) //as long the record is there till the times it exexutes 
		{
			i_roll=rs.getInt("rollno");
			String_name=rs.getString("name");
			dm1 =rs.getInt("m1");
			total=rs.getInt("tot");
			
			System.out.println(i_roll+"_"+String_name+"_"+ dm1 + "__" +total);

		}
		close() ;
		
	}

	
	public static void main(String args[]) throws SQLException
	{
	    sqlquery  sqlobj=new sqlquery();
		sqlobj.selectWhere();
		//sqlobj.close();
			
	}

	
}