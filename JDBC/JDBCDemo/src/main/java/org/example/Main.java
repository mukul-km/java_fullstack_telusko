package org.example;

/*  JDBC Steps
1. import Package
2. load and register (optional)
3. create connection
4. create statement
5. execute statement
6. process the result
7. close
 */

import java.sql.*; // Step 1

public class Main {
    static void main() throws Exception {


        String url = "jdbc:mysql://localhost:3306/demo";
        String username = "root";
        String password = "1234";
        String query = "INSERT INTO students VALUES (?, ?, ?)";

        //Class.forName("com.mysql.cj.jdbc.Driver"); // Step 2

        Connection conn = DriverManager.getConnection(url, username, password); // Step 3
        System.out.println("Connected to database successfully");

//        Statement st = conn.createStatement(); // Step 4

//        PreparedStatement pst = conn.prepareStatement(query);
//
//        pst.setInt(1, 5);
//        pst.setString(2, "Himanshu");
//        pst.setDouble(3, 100);
//
//        pst.execute();

//        ResultSet rs = st.executeQuery(query); // Step 5

//        st.execute(sql);

        // Single row result
//        rs.next();
//        String name = rs.getString("sname");
//        System.out.println(name);

        // Multiple row result
//        while(rs.next()){
//            String name = rs.getString("sname");
//            System.out.println(name);
//        }

        conn.close(); // Step 6
    }
}
