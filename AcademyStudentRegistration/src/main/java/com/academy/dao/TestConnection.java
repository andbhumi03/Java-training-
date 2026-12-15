
package com.academy.dao;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection con = DBconnection.getConnection();

            if (con != null) {
                System.out.println("Database Connected Successfully!");
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
