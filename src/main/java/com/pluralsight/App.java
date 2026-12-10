package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.getenv("DB_PASSWORD");
        System.out.print("DB_PASSWORD char length: "+System.getenv("DB_PASSWORD").length()+"\n");
        // Workbook 7a pp. 112 and 115
        // The password comes from the DB_PASSWORD environment variable, set in IntelliJ's run configuration
        BasicDataSource dataSource = new BasicDataSource();

        // the database name at the end of the URL works like USE Northwind;
        dataSource.setUrl("jdb"+"c:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);
        System.out.print("CategoryID to search for: ");
        String lastName = scanner.nextLine();

        // a ? where the user's text goes: it can only ever be a value, never SQL
        String sql = """
                
                SELECT ProductName, UnitPrice, CategoryName, UnitsInStock, Categories.CategoryID
                FROM Products
                JOIN Categories
                    ON products.CategoryID = categories.CategoryID
                ORDER BY categories.CategoryID = ?""";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lastName);

            try (ResultSet resultSet = statement.executeQuery()) {
                int count = 0;
                System.out.println("| ID |    Product    |    UnitPrice    |    TotalInStock    |    Category    |");
                while (resultSet.next()) {
                    System.out.printf("""
                            | %s  | %s | %s | %s | %s |
                            """,
                            resultSet.getString("CategoryID"),
                            resultSet.getString("ProductName"),
                            resultSet.getString("UnitPrice"),
                            resultSet.getString("UnitsInStock"),
                            resultSet.getString("CategoryName")
                    );
                    count = count + 1;
                }
                System.out.println(count + " CategoryID(s) found");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}
//first_name