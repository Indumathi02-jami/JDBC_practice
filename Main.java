import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc";
        String username = "root";
        String password = "password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO student VALUES (?, ?, ?)";

            String sqlres = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);

            PreparedStatement psres = con.prepareStatement(sqlres);
            ps.setInt(1, 2);
            ps.setString(2, "Abhi");
            ps.setInt(3, 40);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row inserted.");

            ResultSet rs = psres.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}