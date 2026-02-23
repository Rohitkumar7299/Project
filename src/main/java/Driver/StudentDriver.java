package Driver;
import java.sql.*;
import java.util.*;
import Entity.StudentEntity;
public class StudentDriver {

    private static String url = "jdbc:postgresql://localhost:5433/student";
    private static String user = "postgres";
    private static String pswd = "123";

        private static final String INSERT_SQL =
                "INSERT INTO student (name,email,address) VALUES (?,?,?)";
        private static final String SELECT_ALL =
                "SELECT * FROM student";
        private static final String DELETE_SQL =
                "DELETE FROM student WHERE id=?";
        private static final String SELECT_BY_ID =
                "SELECT * FROM student WHERE id=?";
        private static final String UPDATE_SQL =
                "UPDATE student SET name=?,email=?,address=? WHERE id=?";

        protected Connection getConnection() throws Exception {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, pswd);
        }

        // Insert
        public void insertStudent(StudentEntity s) throws Exception {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(INSERT_SQL);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getAddress());
            ps.executeUpdate();
            con.close();
        }

        // Select All
        public List<StudentEntity> selectAllStudents() throws Exception {
            List<StudentEntity> list = new ArrayList<>();
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(SELECT_ALL);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new StudentEntity(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }
            con.close();
            return list;
        }

        // Delete
        public void deleteStudent(int id) throws Exception {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(DELETE_SQL);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();
        }

        // Select by ID
        public StudentEntity selectStudent(int id) throws Exception {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(SELECT_BY_ID);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            StudentEntity s = null;

            if (rs.next()) {
                s = new StudentEntity(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("address")
                );
            }
            con.close();
            return s;
        }

        // Update
        public void updateStudent(StudentEntity s) throws Exception {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(UPDATE_SQL);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getAddress());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
            con.close();
        }
    }
