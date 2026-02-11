import java.sql.*;

public class JDBCDemo {

    public static void main(String[] args) throws Exception {
        readRecords();
    }    

    public static void readRecords() throws Exception {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String passWord = "Test";
        String query = "SELECT * FROM employee";

        Connection con = DriverManager.getConnection(url,userName,passWord);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()) {
            System.out.println("Id: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Salary: " + rs.getInt(3));
        }

        rs.close();
        st.close();
        con.close();
    }
}
