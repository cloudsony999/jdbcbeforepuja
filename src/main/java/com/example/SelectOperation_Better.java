package com.example;

import com.example.config.Helper;
import com.sun.jdi.IntegerType;

import java.sql.*;

public class SelectOperation_Better {
    //generate forward only resultset
       void talk() throws SQLException {
        try(Connection con= Helper.makeCon())
        {
            Statement stmt = con.createStatement();
            //it will create forward only resultset.
            ResultSet rs=stmt.executeQuery("select ename,sal,job from emp");
            while(rs.next()){
                IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                        rs.getString("job"));
                        }
        }
       }
////generate both way scrollable resultset
    void talk_dynamic() throws SQLException {
        try(Connection con= Helper.makeCon())
        {
            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);
            //it will create  only resultset.
            ResultSet rs=stmt.executeQuery("select ename,sal,job from emp");
            IO.println("-----forward direction-----------------");
            while(rs.next()){
                IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                        rs.getString("job"));
            }

            IO.println("-----reverse direction-----------------");
            while(rs.previous()){
                IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                        rs.getString("job"));
                     }
           int recNo= Integer.parseInt( IO.readln("koto number lagre re?"));
            rs.absolute(recNo);
            IO.println("required "+recNo+" data is ....");
            IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                    rs.getString("job"));

            rs.relative(+2);

            IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                    rs.getString("job"));
        }
    }

//    static  void show(ResultSet rs,String e,int s,String j)throws SQLException
//    {
//        IO.println("ename:- "+rs.getString("ename")+" sal:- "+rs.getInt("sal")+" job:- "+rs.getString("job"));
//    }


    void talk_Selective() throws SQLException {
        try(Connection con= Helper.makeCon())
        {
            //Statement stmt = con.createStatement();
            //PRE COMPILE SQL
            PreparedStatement ps = con.prepareStatement("select ename,sal,job from emp where deptno=? and job=?");
            ps.setInt(1, 30);
            ps.setString(2, "SALESMAN" );
            ResultSet rs=ps.executeQuery();
            IO.println("-------------running for deptno 30------------------");
            while(rs.next()){
                IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                        rs.getString("job"));
            }

            IO.println("-------------running for deptno 20------------------");
            ps.setInt(1, 20);
            ps.setString(2, "CLERK" );
            rs=ps.executeQuery();
            while(rs.next()){
                IO.println("ename is "+ rs.getString("ename")+" sal is "+ rs.getInt("sal")+" job is "+
                        rs.getString("job"));
            }


        }
    }
    public static void main(String[] args) {
        SelectOperation_Better selectOperation = new SelectOperation_Better();
        try {
           // selectOperation.talk();
           //selectOperation.talk_dynamic();
            selectOperation.talk_Selective();
        } catch (SQLException ex) {
            IO.println("SQL Exception: " + ex.getMessage());
        }
        catch (Exception ex) {
            IO.println(" GENERAL Exception: " + ex.getMessage());
        }
    }
}
