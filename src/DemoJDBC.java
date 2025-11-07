
//       Steps for creating a connection
//        1.Import Package - import java.sql.*;
//        2.Load and register Driver - use forName("Driver name" )
//        3.Create Connection - Connection conn = DriverManager.getConnection(_,_,_);
//        4.Create Statement
//        5.Execute Statements
//        6.Close the connection.

import java.sql.*;
public class DemoJDBC {

    public static void main(String[] args) {
        // Database Credentials
        String url="jdbc:postgresql://localhost:5434/javaDemo";
        String userName= "postgres";
        String password="Champ@1911";
        // Query Strings
        String readQuery = "select * from student";
        String insertQuery="insert into student values(5,'Max', 76)";
        String updateQuery="update student set name='Max Milan' where id=5";
        String deleteQuery="delete from student where id=5";

        try {
            Class.forName("org.postgresql.Driver"); // this is optional
            System.out.println("Driver has been loaded successfully.");
        }catch(ClassNotFoundException e){
            System.out.println("Error: couldn't load PostgreSQL Driver  ");
        }
        // Loading and registering driver
        try {
            Connection conn=DriverManager.getConnection(url,userName,password);
            System.out.println("Connection has been established.");
            Statement st= conn.createStatement();
            // read Data
            ResultSet rs=  st.executeQuery(readQuery);
            System.out.println("Query has been executed successfully.");
//            if(rs.next()) { // setting the pointer in the table - first row!
//                String name = rs.getString("name");
//                System.out.println(name);
//                conn.close();
//                System.out.println("The connection has been closed.");
//            }else{
//                System.out.println(" Connection has been closed.");
//            }
            while(rs.next()){
                System.out.print(rs.getInt(1)+ " ");
                System.out.print(rs.getString(2)+" ");
                System.out.println(rs.getInt(3));

            }
            // insertion
            st.execute(insertQuery);
            System.out.println("Data has been inserted");
            rs= st.executeQuery(readQuery);
            while(rs.next()){
                System.out.print(rs.getInt(1)+ " " + rs.getString(2)+" "+rs.getInt(3));
                System.out.println();
            }
            // updation
            st.execute(updateQuery);
            System.out.println("updation has been done");
            rs= st.executeQuery(readQuery);
            while(rs.next()){
                System.out.print(rs.getInt(1)+ " " + rs.getString(2)+" "+rs.getInt(3));
                System.out.println();
            }
            //deletion
            st.execute(deleteQuery);
            System.out.println("data has been deleted");
            rs= st.executeQuery(readQuery);
            while(rs.next()){
                System.out.print(rs.getInt(1)+ " " + rs.getString(2)+" "+rs.getInt(3));
                System.out.println();
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error occurred while running the SQL Query!");
        }

    }
}

