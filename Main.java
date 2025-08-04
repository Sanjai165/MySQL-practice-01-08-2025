import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rs", "root", "root");
        if (conn != null) {
            System.out.println("connection successfull");
        } else {
            System.out.println("connection failed");
        }

        // create table in mysql
        String create = "create table if not exists info(" + " regno int primary key," + "name varchar(20))";
        Statement ct = conn.createStatement();
        ct.executeUpdate(create);
        System.out.println("Table created Successfully");

        // (insertion of values in table)

        String r1 = "insert into info values(1,'Sanjai')";
        String r2 = "insert into info values(2,'Prasanth')";
        ct.executeUpdate(r1);
        ct.executeUpdate(r2);
        System.out.println("Two rows inserted Successfully");

        // (updation in table values)

        // String up="update info set name='IYYANAR' where regno=2";
        // ct.executeUpdate(up);
        // System.out.println("Name updated Successfully");

        // (deletion in table value)

        // String dl="delete from info where regno=1";
        // ct.executeUpdate(dl);
        // System.out.println("Name Deleted Successfully");
        conn.close();

    }
}