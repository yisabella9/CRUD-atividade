package com.example.crud.model;


public class RelatorioVenda {

    private int id;
    private String cliente;
    private String produto;
    private int quantidade;
    private double total;
    private String data;

    public RelatorioVenda(int id, String cliente, String produto,
                          int quantidade, double total, String data) {
        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.total = total;
        this.data = data;
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public String getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public double getTotal() { return total; }
    public String getData() { return data; }
}