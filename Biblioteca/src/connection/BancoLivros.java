package connection;
import java.io.*;
import java.sql.*;
public class BancoLivros {
	public Connection con;
	public String URL = "jdbc:postgresql://localhost:5432/bibliotecavirtual";
	public boolean getCon() {
	try {
	con = DriverManager.getConnection(URL, "postgres", "");
	}catch(SQLException e) {
		System.out.println(e.getMessage());
	}
	return true;
	}
}
	
	
	
