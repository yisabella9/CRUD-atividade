package com.example.crud.controller;

import com.example.crud.dao.VendaDAO;
import com.example.crud.model.Venda;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class VendasController {

    @FXML
    private TextField txtClienteId;
    @FXML
    private TextField txtProdutoId;
    @FXML
    private TextField txtQuantidade;
    @FXML
    private TextField txtValorTotal;

    @FXML
    private TableView<Venda> tabelaVendas;

    @FXML
    private TableColumn<Venda, Integer> colId;
    @FXML
    private TableColumn<Venda, Integer> colClienteId;
    @FXML
    private TableColumn<Venda, Integer> colProdutoId;
    @FXML
    private TableColumn<Venda, Integer> colQuantidade;
    @FXML
    private TableColumn<Venda, Integer> colValorTotal;

    private VendaDAO dao = new VendaDAO();
    private Venda vendaSelecionada;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colClienteId.setCellValueFactory(new PropertyValueFactory<>("clienteId"));
        colProdutoId.setCellValueFactory(new PropertyValueFactory<>("produtoId"));
        colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colValorTotal.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));

        atualizarTabela();
    }

    private void atualizarTabela() {
        try {
            tabelaVendas.setItems(FXCollections.observableArrayList(dao.listarTodos()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void salvarVenda() {

        try {

            Venda v = new Venda(
                    Integer.parseInt(txtClienteId.getText()),
                    Integer.parseInt(txtProdutoId.getText()),
                    Integer.parseInt(txtQuantidade.getText()),
                    Double.parseDouble(txtValorTotal.getText())
            );

            dao.salvar(v);

            atualizarTabela();
            limparCampos();

        } catch (Exception e) {
            exibirAlerta("Erro", e.getMessage());
        }
    }

    @FXML
    public void excluirVenda() {

        if (vendaSelecionada != null) {

            try {
                dao.deletar(vendaSelecionada.getId());
                atualizarTabela();
                limparCampos();
            } catch (Exception e) {
                exibirAlerta("Erro", e.getMessage());
            }
        }
    }

    @FXML
    public void selecionarItem() {

        vendaSelecionada = tabelaVendas.getSelectionModel().getSelectedItem();

        if (vendaSelecionada != null) {
            txtClienteId.setText(String.valueOf(vendaSelecionada.getClienteId()));
            txtProdutoId.setText(String.valueOf(vendaSelecionada.getProdutoId()));
            txtQuantidade.setText(String.valueOf(vendaSelecionada.getQuantidade()));
            txtValorTotal.setText(String.valueOf(vendaSelecionada.getValorTotal()));
        }
    }

    @FXML
    public void limparCampos() {
        txtClienteId.clear();
        txtProdutoId.clear();
        txtQuantidade.clear();
        txtValorTotal.clear();

        vendaSelecionada = null;
        tabelaVendas.getSelectionModel().clearSelection();
    }

    private void exibirAlerta(String titulo, String msg) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.show();
    }
}