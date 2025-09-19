package org.example;

import java.sql.*;

public class jdbc {

    public static void main(String[] args) throws SQLException {


        //mysql
        String query = "select * from Product";
        String url = "jdbc:mysql://localhost:3306/jdbcexapmle";
        String userName ="root";
        String password = "girija@2002";

        Connection conn = DriverManager.getConnection(url , userName , password);
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("id\tproductName\tprice");

        while (rs.next()){
            int idNo = rs.getInt("id");
            String productName = rs.getString("productName");
            String Price = rs.getString("price");

            System.out.println(idNo + "\t" + productName +"\t\t\t"+ Price);
        }


    }
}
