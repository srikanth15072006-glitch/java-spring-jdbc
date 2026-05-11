package spring.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class EmpDao {

    private String driver;
    private String url;
    private String username;
    private String password;

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void inserttest(int id, String name, double salary) {

        try {

            Class.forName(driver);

            Connection con =
                    DriverManager.getConnection(url, username, password);

            String query =
                    "insert into testvalues(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}