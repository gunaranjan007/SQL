import java.sql.*;
class sqlBasics
{
	public static void main(String args[])
	{
		Connection c=null;  //it is nothing 
		try
		{
			Class.forName("org.sqlite.JDBC");
			c=DriverManager.getConnection("JDBC:sqlite:studb.db");
			//.db is extension for database (studb is the name of the Database)
		}
		catch(Exception e)  //IF exceptionally the error or database will not been created this occurs 
		{
			System.err.println(e.getClass().getName()+"  "+e.getMessage());
			System.exit(0);//Means the message Was succesfull
		}
		System.out.print("The Database were created Succesfully");
	}
}                          				