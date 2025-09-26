package com.example;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class Test {
    public static Connection con;
    void describeProduct() throws SQLException {
        con=Helper.makeCon();
        DatabaseMetaData db=con.getMetaData();
        IO.println("The product name is "+db.getDatabaseProductName());
        IO.println("The product version is "+db.getDatabaseProductVersion());
        IO.println("support transaction "+db.supportsTransactions());
        IO.println("user name is "+db.getUserName()+" Url is "+db.getURL());
    }
    public static void main(String[] args) {
        IO.println("My Java version is  "+System.getProperty("java.version"));
        Test test=new Test();
        try {
            test.describeProduct();
        } catch (SQLException ex) {
            IO.println("the SQL error is "+ex);
        }
        catch (Exception ex) {
            IO.println("the general error is "+ex);
        }

    }
}
