/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Haftom
 */

import java.sql.Connection;
import java.sql.DriverManager;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        // 1. Access the Payara naming directory
        InitialContext ctx = new InitialContext();
        
        // 2. Look up the JNDI name you created in the console
        DataSource ds = (DataSource) ctx.lookup("jdbc/studentdb");
        
        // 3. Get a connection from the pool that Payara already managed
        return ds.getConnection();
    }
}