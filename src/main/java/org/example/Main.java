package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {
        ConnectDatabase db = new ConnectDatabase();
        db.connection();
    }
}