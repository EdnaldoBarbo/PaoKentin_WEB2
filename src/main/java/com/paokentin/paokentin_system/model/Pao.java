package com.paokentin.paokentin_system.model;

public class Pao {
    private int id;
    private String nome;
    private String descricao;
    private int tempoPreparoMinutos;
    private String corHex;

    public Pao() {}

    public Pao(int id, String nome, String descricao, int tempoPreparoMinutos, String corHex) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.tempoPreparoMinutos = tempoPreparoMinutos;
        this.corHex = corHex;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public int getTempoPreparoMinutos() { return tempoPreparoMinutos; }
    public void setTempoPreparoMinutos(int tempoPreparoMinutos) { this.tempoPreparoMinutos = tempoPreparoMinutos; }
    public String getCorHex() { return corHex; }
    public void setCorHex(String corHex) { this.corHex = corHex; }
}