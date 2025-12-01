package pratice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class newtable {

	public static void main(String[] args) throws Exception{
		String url="jdbc:mysql://localhost:3306/bhuvi";
		String username="root";
		String password="1234";
		
		Connection a=DriverManager.getConnection(url, username, password);
		Statement b= a.createStatement();
		
// rule 1 crate the table 
		String aa="create table maths (name varchar(15),mark int);";
		
		try {
			b.executeUpdate(aa);
		} catch (Exception e) {
			System.out.println("table is already there");
		};
		
// rule number 2 insert the values 
		String bb="insert into  maths values('mani',60),('bhuvi',50);";
		try {
			b.executeUpdate(bb);
		} catch (Exception e) {
			System.out.println("the values are not inserted ");
		};
		
// rule number 3 print the table
		String cc="select * from maths";
		ResultSet d=b.executeQuery(cc);
		
		while(d.next()) {
			System.out.print(d.getString(1));
			System.out.print(" ");
			System.out.print(d.getInt(2));
			System.out.println("");
		}
		

	}

}
