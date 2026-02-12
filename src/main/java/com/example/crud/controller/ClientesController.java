package com.example.crud.controller;

import com.example.crud.dao.ClienteDAO;
import com.example.crud.model.Cliente;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClientesController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private TextField txtTelefone;

    @FXML private TableView<Cliente> tabelaClientes;

    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String> colNome;
    @FXML private TableColumn<Cliente, String> colEmail;
    @FXML private TableColumn<Cliente, String> colTelefone;

    private ClienteDAO dao = new ClienteDAO();
    private Cliente clienteSelecionado;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        atualizarTabela();
    }

    private void atualizarTabela() {

        try {
            tabelaClientes.setItems(
                    FXCollections.observableArrayList(dao.listarTodos())
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void salvarCliente() {

        try {

            if (clienteSelecionado == null) {

                Cliente novo = new Cliente(
                        txtNome.getText(),
                        txtEmail.getText(),
                        txtTelefone.getText()
                );

                dao.salvar(novo);

            } else {

                clienteSelecionado.setNome(txtNome.getText());
                clienteSelecionado.setEmail(txtEmail.getText());
                clienteSelecionado.setTelefone(txtTelefone.getText());

                dao.atualizar(clienteSelecionado);
            }

            atualizarTabela();
            limparCampos();

        } catch (Exception e) {
            exibirAlerta("Erro", e.getMessage());
        }
    }

    @FXML
    public void excluirCliente() {

        if (clienteSelecionado != null) {

            try {
                dao.deletar(clienteSelecionado.getId());
                atualizarTabela();
                limparCampos();
            } catch (Exception e) {
                exibirAlerta("Erro", e.getMessage());
            }
        }
    }

    @FXML
    public void selecionarItem() {

        clienteSelecionado =
                tabelaClientes.getSelectionModel().getSelectedItem();

        if (clienteSelecionado != null) {

            txtNome.setText(clienteSelecionado.getNome());
            txtEmail.setText(clienteSelecionado.getEmail());
            txtTelefone.setText(clienteSelecionado.getTelefone());
        }
    }

    @FXML
    public void limparCampos() {

        txtNome.clear();
        txtEmail.clear();
        txtTelefone.clear();

        clienteSelecionado = null;
        tabelaClientes.getSelectionModel().clearSelection();
    }

    private void exibirAlerta(String titulo, String msg) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.show();
    }
}