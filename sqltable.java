import java.sql.*;
class sqltable
{
	public static void main(String args[])
	{
		Connection c=null;  //it is nothing 
		Statement stmt=null;
		try
		{
			Class.forName("org.sqlite.JDBC");
			c=DriverManager.getConnection("JDBC:sqlite:tabledb.db");
			//.db is extension for database (tabledb is the name of the Database)
			stmt=c.createStatement();  //connection btw the statement ansd connection 
									// Table name
			String sql="CREATE TABLE stutable(rollno int primary key not null,"+
			"name text not null,"+  
			"m1 int not null ,"+
			"m2 int not null,"+
			"m3 int not null,"+
			"m4 int not null,"+
			"m5 int not null,"+
			"tot int not null)";
			
			stmt.executeUpdate(sql);//Basically an insert method from JBDC
			stmt.close();
			c.close();	
		}
		catch(Exception e)  //IF exceptionally the error or database will not been created this occurs 
		{
			System.err.println(e.getClass().getName()+"  "+e.getMessage());
			System.exit(0);//Means the message Was succesfull
		}
		finally
		{	
			System.out.print("The Database were created Succesfully");
		}
	}
}                          				