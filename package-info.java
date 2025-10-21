package ro.emanuel.jdbc;


import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class JDBC1 {

	public static void main(String[] args) throws SQLException {
		Properties connectionProps = new Properties();
		connectionProps.put("user", "root");
		connectionProps.put("password", "");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/oop2025", connectionProps);

		
		//insert:
		String insertQuery = "insert into curs (profesor, nota, absente) values ('marian', '10', '1')";
		//STATEMENT:
	Statement s = conn.createStatement();
	
	s.executeUpdate(insertQuery);
	
	s.close();
	
		String updateQuery = "update curs set nota = '7', absente = '5' where id = '6'";
	Statement s1 = conn.createStatement();
		s1.executeUpdate(updateQuery);
	
//	//delete from database
	String deleteQuery = "delete from curs where id >= 4";
		Statement s2 = conn.createStatement();
		int ceva = s2.executeUpdate(deleteQuery);
		s2.close();
//		
		System.out.println(ceva);
//		
		//read: LISTAM TOATE LINIILE DIN CONSOLA
		
		String readQuery ="select * from curs";
		Statement s3 = conn.createStatement();
	
		ResultSet rs = s3.executeQuery(readQuery);
		
		rs.next();
		System.out.println("Id: " + rs.getInt("ID") + " / Profesor " + rs.getString("profesor") + " / Nota: " 
				+ rs.getInt("nota") + " / Absente: " + rs.getInt("absente"));
		s3.close();
				
		
		conn.close();
	}

}
