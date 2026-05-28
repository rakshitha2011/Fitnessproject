import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {

    public void insertUser(User user) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO bmi_users VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, user.getUserid());
            ps.setString(2, user.getName());
            ps.setInt(3, user.getAge());
            ps.setString(4, user.getGender());
            ps.setDouble(5, user.getHeight());
            ps.setDouble(6, user.getWeight());
            ps.setDouble(7, user.getBmi());
            ps.setString(8, user.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Data Inserted Successfully!"
                );
            }

            ps.close();
            con.close();

        }
        catch (Exception e) {

            System.out.println(e);

        }
    }
}