3. JDBC – CRUD Operations (
Example using MySQL database

CREATE TABLE student(
id INT,
name VARCHAR(50)
);

Java Program:
import java.sql.*;

public class JDBCCRUD {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/test","root","password");

            Statement st = con.createStatement();

            // CREATE / INSERT
            st.executeUpdate("insert into student values(1,'Ravi')");

            // READ
            ResultSet rs = st.executeQuery("select * from student");

            while(rs.next()) {
                System.out.println(rs.getInt(1)+" "+rs.getString(2));
            }

            // UPDATE
            st.executeUpdate("update student set name='Kumar' where id=1");

            // DELETE
            st.executeUpdate("delete from student where id=1");

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}