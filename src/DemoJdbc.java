import java.sql.*;
public class DemoJdbc {
    public static void main(String[] args)throws Exception {

       String url="jdbc:postgresql://localhost:5432/demo";
       String pass="nasima";
       String username="postgres";
       String sql="insert into student values(?,?,?)";

       Class.forName("org.postgresql.Driver");
       Connection con=DriverManager.getConnection(url,username,pass);
       PreparedStatement st=con.prepareStatement(sql);
       st.setInt(1,6d);
       st.setString(2,"Max");
       st.setInt(3,45);
       st.execute();
       st.close();



    }
}
