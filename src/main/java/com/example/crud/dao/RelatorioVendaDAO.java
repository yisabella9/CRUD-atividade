package com.example.crud.dao;

import com.example.crud.conexao;
import com.example.crud.model.RelatorioVenda;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RelatorioVendaDAO {

    public List<RelatorioVenda> listar() {

        List<RelatorioVenda> lista = new ArrayList<>();

        String sql = """
            SELECT v.id,
                   c.nome AS cliente,
                   p.nome AS produto,
                   v.quantidade,
                   (v.quantidade * p.preco) AS total,
                   v.data_venda
            FROM venda v
            JOIN cliente c ON v.cliente_id = c.id
            JOIN produto p ON v.produto_id = p.id
        """;

        try (Connection conn = com.example.crud.conexao.conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                lista.add(new RelatorioVenda(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("produto"),
                        rs.getInt("quantidade"),
                        rs.getDouble("total"),
                        rs.getString("data_venda")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}