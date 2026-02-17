package TA;
import java.sql.*;

public class JDBC_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/user_management", "root", "Saritha@2003");
			CallableStatement cs = con.prepareCall("{CALL getUserDetails()}");
			ResultSet rs = cs.executeQuery();
			
			System.out.printf("%-8s %-15s %-25s %-12s %-15s%n",
                    "ID", "Name", "Email", "Status", "Joining Date");
			while (rs.next()) {
				System.out.printf("%-8d %-15s %-25s %-12s %-15s%n",
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("status"),
                        rs.getDate("joining_date"));
			}
			rs.close();
			cs.close();
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
