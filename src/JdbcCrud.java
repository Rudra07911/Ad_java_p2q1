import java.sql.*;

public class JdbcCrud {
    public static void main(String[] args) {

        String url = "";
        String user = "";
        String pass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);
            Statement stmt = con.createStatement();

            String insertSql = "INSERT INTO employees(eid, ename, basic) VALUES (1, 'A.Sinha', 28000)";
            int rowsInserted = stmt.executeUpdate(insertSql);
            System.out.println("Inserted rows: " + rowsInserted);

            String selectSql = "SELECT * FROM employees";
            ResultSet rs = stmt.executeQuery(selectSql);
            System.out.println("\n Employee Records");
            while (rs.next()) {
                int id = rs.getInt("eid");
                String name = rs.getString("ename");
                int salary = rs.getInt("basic");
                System.out.println(id + " | " + name + " | " + salary);
            }

            String updateSql = "UPDATE employees SET basic = basic + 2000 WHERE eid = 1";
            int rowsUpdated = stmt.executeUpdate(updateSql);
            System.out.println("\nUpdated rows: " + rowsUpdated);

            String deleteSql = "DELETE FROM employees WHERE eid = 1";
            int rowsDeleted = stmt.executeUpdate(deleteSql);
            System.out.println("Deleted rows: " + rowsDeleted);

            rs.close();
            stmt.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}