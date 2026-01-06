import java.sql.*;

public class SimpleExample {

    private static String serverName = "localhost";
    private static String databaseName = "my_database";
    private static String url = "jdbc:mysql://" + serverName + "/" + databaseName;
    private static String username = "root";
    private static String password = "Ihubev1488228_";

    public static void main(String[] args) {
        Connection connection;
        try {
            String driverName = "com.mysql.jdbc.Driver";
            Class.forName(driverName);
            connection = DriverManager.getConnection(url,username, password);
            String query = "SELECT * FROM my_table";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            String tmp;
            while (resultSet.next()) {
                tmp = resultSet.getString("second");
                System.out.println(tmp);
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
