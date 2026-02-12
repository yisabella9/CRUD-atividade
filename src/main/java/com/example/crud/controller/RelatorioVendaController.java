package com.example.crud.controller;

import com.example.crud.model.RelatorioVenda;
import com.example.crud.dao.RelatorioVendaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RelatorioVendaController {

    @FXML
    private TableView<RelatorioVenda> tabela;

    @FXML
    private TableColumn<RelatorioVenda, Integer> colId;

    @FXML
    private TableColumn<RelatorioVenda, String> colCliente;

    @FXML
    private TableColumn<RelatorioVenda, String> colProduto;

    @FXML
    private TableColumn<RelatorioVenda, Integer> colQuantidade;

    @FXML
    private TableColumn<RelatorioVenda, Double> colTotal;

    @FXML
    private TableColumn<RelatorioVenda, String> colData;

    private RelatorioVendaDAO dao = new RelatorioVendaDAO();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colProduto.setCellValueFactory(new PropertyValueFactory<>("produto"));
        colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));

        atualizarTabela();
    }

    private void atualizarTabela() {

        ObservableList<RelatorioVenda> lista =
                FXCollections.observableArrayList(dao.listar());

        tabela.setItems(lista);
    }
}
