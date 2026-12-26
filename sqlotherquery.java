import java.util.Scanner;
import java.sql.*;

class sqlotherquery
{
	static Scanner input = new Scanner(System.in);
	Connection c=null;
	Statement stmt=null;
	sqlotherquery()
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
	public void selectMth() throws SQLException
	{
		int m1total=0;
		
		ResultSet rs=stmt.executeQuery("SELECT m1 FROM stutable");
		while(rs.next()) //as long the record is there till the times it exexutes 
		{
			
			m1total+=rs.getInt("m1");	
		}
		System.out.println("Average Mark in Tamil:"+m1total/12);
		
	}
	public void close() throws SQLException
	{
		stmt.close();
		c.close();	
	}	
	public static void main(String args[]) throws SQLException
	{
	    sqlotherquery  sqlobj=new sqlotherquery();
		sqlobj.selectMth();
		sqlobj.close();
			
	}

	
}