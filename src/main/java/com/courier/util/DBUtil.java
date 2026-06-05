package com.courier.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtil {
private static final DBUtil instance=new DBUtil();
private Connection connection=null;
private DBUtil() {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		String url="jdbc:oracle:thin:@localhost:1521:xe";
		connection=DriverManager.getConnection(url,"jdbc","parcel");
		if(connection!=null)
		{
			connection.setAutoCommit(false);
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public static DBUtil getInstance() {
	return instance;
}
public Connection getDBConnection() {
	return this.connection;
}
}
	


