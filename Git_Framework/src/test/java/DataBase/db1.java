package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class db1 {

	public static void main(String[] args) {

	Connection con=null;
	Statement stat=null;
	ResultSet res=null;
	
	try {
		//create database
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/","root","root");
		stat=con.createStatement();
		stat.executeUpdate("CREATE DATABASE IF NOT EXISTS companydb");
		System.out.println("database created");
		
		//use database
		stat.execute("USE companydb");
		
		//create table
		stat.executeUpdate(	
				"CREATE TABLE IF NOT EXISTS employee(" +
				"id INT PRIMARY KEY," +
				"name VARCHAR(50)," +
				"salary DOUBLE)");
			System.out.println("table created");
	
		//insert record
			stat.executeUpdate("INSERT INTO employee VALUES(109,'namitha',50000)");
			stat.executeUpdate("INSERT INTO employee VALUES(111,'na',40000)");
			stat.executeUpdate("INSERT INTO employee VALUES(110,'nam',30000)");
			System.out.println("recorts inserted");
			
			//result
			res=stat.executeQuery("SELECT * FROM employee");
			while(res.next()) {
				System.out.println(res.getInt("id") + "|" + res.getString("name") + "|" + res.getDouble("salary"));			
			}
			
			//record update
			stat.executeUpdate("UPDATE employee SET salary=6000 WHERE id=101");
			System.out.println("record updated");
			
			res=stat.executeQuery("SELECT * FROM employee");
			while(res.next()) {
				System.out.println(res.getInt("id") + "|" + res.getString("name") + "|" + res.getDouble("salary"));			
			}
			
			//delete table
			stat.executeUpdate("DROP TABLE employee");
			System.out.println("Table deleted successfully");
			
		
			//delete database
			stat.executeUpdate("DROP DATABASE companydb");
			System.out.println("Database deleted successfully");
			
	}catch(Exception e) {
		System.out.println("exception occured");
		e.printStackTrace();
	}

	}

}
