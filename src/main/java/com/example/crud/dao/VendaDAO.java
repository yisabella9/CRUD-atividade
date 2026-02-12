package com.example.crud.dao;

import com.example.crud.model.Venda;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

    public class VendaDAO {
        private Connection connection;

        public VendaDAO() {
            this.connection = new ConnectionFactory().getConnection();
        }

        public void salvar(Venda venda) throws SQLException {
            String sql = "INSERT INTO venda (cliente_id, produto_id, quantidade, valorTotal) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, venda.getClienteId());
                stmt.setInt(2, venda.getProdutoId());
                stmt.setInt(3, venda.getQuantidade());
                stmt.setDouble(4, venda.getValorTotal());

                stmt.executeUpdate();
            }
        }

        public List<Venda> listarTodos() throws SQLException {
            List<Venda> lista = new ArrayList<>();
            String sql = "SELECT * FROM venda";
            try (PreparedStatement stmt = connection.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Venda v = new Venda();

                    v.setId(rs.getInt("id"));
                    v.setClienteId(rs.getInt("cliente_id"));
                    v.setProdutoId(rs.getInt("produto_id"));
                    v.setQuantidade(rs.getInt("quantidade"));
                    v.setValorTotal(rs.getDouble("valor_total"));

                    lista.add(v);
                }
            }

            return lista;
        }

        public void deletar(int id) {

        }
    }


