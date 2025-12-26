package jdbcdemo;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertStudent {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setString(2, "Amit");
            ps.setInt(3, 20);

            ps.executeUpdate();
            System.out.println("Record inserted");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
