import java.util.Scanner;
import java.sql.*;
class SelectQuery
{
	Connection c=null;
	Statement stmt=null;
	
	SelectQuery() //Constructor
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
			System.err.println(e.getClass().getName()+" "+e.getMessage()+" ");
			System.exit(0);
		}
	}
	public void selectWhere() throws SQLException
	{
		int drollNo=0,d1mark=0;
		String dName;
		int mark=0;
		
		System.out.print("Enter mark 1:");
			mark=input.nextInt();
		
        String sqlQuery = ("SELECT * FROM stutable WHERE m1 >= " + mark + ";");
		//String sqlQuery = ("SELECT * FROM stutable");
		
		ResultSet rs=stmt.executeQuery(sqlQuery);
		while(rs.next())  //Iterate through to the next Line
		{
			System.out.println("printing records");
			drollNo=rs.getInt("rollno");
			dName=rs.getString("name");
			d1mark=rs.getInt("m1");
	
			System.out.print(drollNo+"_"+dName+"_"+d1mark);			
		}	
		rs.close();		
	}
	public void closeConnection() throws SQLException
	{
		stmt.close();
		c.close();

	}
	static Scanner input=new Scanner(System.in);
	public static void main(String args[]) throws SQLException
	{
		SelectQuery queryobj=new SelectQuery();
		queryobj.selectWhere();
		queryobj.closeConnection();
			
	}
	
}