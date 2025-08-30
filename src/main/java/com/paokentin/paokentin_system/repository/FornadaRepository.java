package com.paokentin.paokentin_system.repository;

import com.paokentin.paokentin_system.model.Fornada;
import com.paokentin.paokentin_system.model.Pao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class FornadaRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PaoRepository paoRepository;

    private RowMapper<Fornada> fornadaRowMapper() {
        return (rs, rowNum) -> {
            Fornada fornada = new Fornada();
            fornada.setId(rs.getInt("id"));
            fornada.setMomentoInicio(rs.getTimestamp("momento_inicio"));

            int idPao = rs.getInt("id_pao");
            paoRepository.findById(idPao).ifPresent(fornada::setPao);

            return fornada;
        };
    }

    public void save(int idPao) {
        String sql = "INSERT INTO fornada (id_pao, momento_inicio) VALUES (?, ?)";
        jdbcTemplate.update(sql, idPao, new Timestamp(System.currentTimeMillis()));
    }

    public List<Fornada> findUltimasFornadas() {
        String sql = "SELECT * FROM fornada ORDER BY momento_inicio DESC";
        return jdbcTemplate.query(sql, fornadaRowMapper());
    }

    public List<Fornada> findUltimasFornadasPorPao() {
        String sql = "SELECT T1.* FROM fornada T1 " +
                "INNER JOIN (" +
                "    SELECT id_pao, MAX(momento_inicio) AS max_momento_inicio FROM fornada GROUP BY id_pao" +
                ") AS T2 ON T1.id_pao = T2.id_pao AND T1.momento_inicio = T2.max_momento_inicio " +
                "ORDER BY T1.momento_inicio DESC";
        return jdbcTemplate.query(sql, fornadaRowMapper());
    }
}