package com.example;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectOperation {
    public static Connection con;

    void talk() throws SQLException {
        con= Helper.makeCon();
        Statement stmt = con.createStatement();//it will create forward only resultset.
        ResultSet rs=stmt.executeQuery("select ename,sal,job from emp");
        while(rs.next()){
            IO.println("ename:- "+rs.getString("ename")+" sal:- "+rs.getInt("sal")+" job:- "+rs.getString("job"));
        }
       }
    public static void main(String[] args) {
        SelectOperation selectOperation = new SelectOperation();
        try {
           SelectOperation so = new SelectOperation();
           so.talk();
        } catch (SQLException ex) {
            IO.println("the SQL error is "+ex);
        }
        catch (Exception ex) {
            IO.println("the general error is "+ex);
        }
        finally {
            try {
                con.close();
            } catch (SQLException e) {
              IO.println("the connection close problem is "+e);
            }
        }

    }
}
