package com.paokentin.paokentin_system.model;

import java.sql.Timestamp;

public class Fornada {
    private int id;
    private Pao pao;
    private Timestamp momentoInicio;

    public Fornada() {}

    public Fornada(int id, Pao pao, Timestamp momentoInicio) {
        this.id = id;
        this.pao = pao;
        this.momentoInicio = momentoInicio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Pao getPao() { return pao; }
    public void setPao(Pao pao) { this.pao = pao; }
    public Timestamp getMomentoInicio() { return momentoInicio; }
    public void setMomentoInicio(Timestamp momentoInicio) { this.momentoInicio = momentoInicio; }
}