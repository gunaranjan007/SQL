import java.util.Scanner;
import java.sql.*;

class insert_value
{
	Connection c=null;
	Statement stmt=null;
	int dm1=0,dm2=0,dm3=0,dm4=0,dm5=0,dtot=0,dRoll=0;
	String dName="";
	insert_value()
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
	public void dataAccess(int dRoll,String dName,int dm1,int dm2,int dm3,int dm4,int dm5,int dtot) throws SQLException
    {
		String sql="INSERT INTO stutable(rollno,name,m1,m2,m3,m4,m5,tot)"+
					"VALUES('"+ dRoll + "','" + dName+ "','" + dm1 + "','"+dm2 + "','" + dm3 +"','" + dm4+ "','" + dm5 + "','"+ dtot +"')";
			
			stmt.executeUpdate(sql);
			//stmt.prepareStatemet(sql)
			/*value(?,?,?,?)
			pstmt = conn.prepareStatement("INSERT INTO users(name, age, balance, avatar) VALUES(?, ?, ?, ?)"
			
			stmt.setString(1, "Alice");       // Maps Java String to SQLite TEXT
			stmt.setInt(2, 30);              // Maps Java int to SQLite INTEGER
			stmt.setDouble(3, 1250.50		
			*/					
	}
	public void close() throws SQLException
	{
		stmt.close();
		c.commit();
		c.close();	
	}
	public void selectMth() throws SQLException
	{
		int i_roll=0;
		String String_name="";
		//String sql=
		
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
		int total=0, i_roll=0;
		String String_name;
		System.out.print("Enter Total:");
		  int i_total=input.nextInt();
		
		String query = ("SELECT * FROM stutable WHERE tot >= " + i_total + ";");
		
		ResultSet rs=stmt.executeQuery(query);	
		while(rs.next()) //as long the record is there till the times it exexutes 
		{
			i_roll=rs.getInt("rollno");
			String_name=rs.getString("name");
			 total=rs.getInt("tot");
			
			System.out.println(i_roll+"_"+String_name+"_"+total);
		}
		
	}
	
	static Scanner input = new Scanner(System.in);
	public static void main(String args[]) throws SQLException
	{
		insert_value inobj=new insert_value();
		inobj.dataAccess(101,"guna",87,67,86,69,91,400);
		inobj.dataAccess(102,"raj",81,69,71,62,98,381);
		inobj.dataAccess(103,"anbu",54,49,69,71,62,305);
		inobj.dataAccess(104,"ranjan",39,47,54,39,65,244);
		inobj.dataAccess(105,"meena",82,61,85,79,81,388);
		inobj.dataAccess(106,"anitha",77,60,76,89,91,393);
		inobj.dataAccess(107,"tamizh",57,67,76,69,81,350);
		inobj.dataAccess(108,"tharun",87,67,66,39,51,310);
		inobj.dataAccess(109,"krithick",87,67,86,69,91,400);
		inobj.dataAccess(110,"muthu",80,89,86,96,91,442);
		inobj.dataAccess(111,"dharshini",80,89,86,91,99,445);
		inobj.dataAccess(112,"modi",84,67,82,69,71,373);
		
		inobj.selectMth();
		inobj.selectWhere();
		inobj.close();
	}
	
}