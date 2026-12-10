package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        System.getenv("DB_PASSWORD");
        System.out.print("DB_PASSWORD char length: "+System.getenv("DB_PASSWORD").length()+"\n");
        // Workbook 7a pp. 112 and 115
        // The password comes from the DB_PASSWORD environment variable, set in IntelliJ's run configuration
        BasicDataSource dataSource = new BasicDataSource();
        // the database name at the end of the URL works like USE Northwind;
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        String sql = "SELECT ProductName, UnitPrice FROM products";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                String name = resultSet.getString("ProductName");
                BigDecimal price = resultSet.getBigDecimal("UnitPrice");
                System.out.printf("%s: $%.2f%n", name, price);
            }
        } catch (SQLException e) {
            System.out.print(e);
        }
    }
}