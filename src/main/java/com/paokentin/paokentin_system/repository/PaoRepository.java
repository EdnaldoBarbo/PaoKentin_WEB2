package com.paokentin.paokentin_system.repository;

import com.paokentin.paokentin_system.model.Pao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class PaoRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private RowMapper<Pao> paoRowMapper() {
        return (rs, rowNum) -> {
            Pao pao = new Pao();
            pao.setId(rs.getInt("id"));
            pao.setNome(rs.getString("nome"));
            pao.setDescricao(rs.getString("descricao"));
            pao.setTempoPreparoMinutos(rs.getInt("tempo_preparo_minutos"));
            pao.setCorHex(rs.getString("cor_hex"));
            return pao;
        };
    }

    public void save(Pao pao) {
        String sql = "INSERT INTO pao (nome, descricao, tempo_preparo_minutos, cor_hex) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, pao.getNome(), pao.getDescricao(), pao.getTempoPreparoMinutos(), pao.getCorHex());
    }

    public List<Pao> findAll() {
        String sql = "SELECT * FROM pao";
        return jdbcTemplate.query(sql, paoRowMapper());
    }

    public Optional<Pao> findById(int id) {
        String sql = "SELECT * FROM pao WHERE id = ?";
        return jdbcTemplate.query(sql, paoRowMapper(), id).stream().findFirst();
    }
}