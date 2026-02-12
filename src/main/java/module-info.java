module com.example.crud {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.crud to javafx.fxml;
    opens com.example.crud.controller to javafx.fxml;

    exports com.example.crud;
    exports com.example.crud.controller;
    exports com.example.crud.model;
    exports com.example.crud.dao;
    exports com.example.crud.conexao;
}