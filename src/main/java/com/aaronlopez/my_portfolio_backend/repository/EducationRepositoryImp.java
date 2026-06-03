package com.aaronlopez.my_portfolio_backend.repository;

import com.aaronlopez.my_portfolio_backend.model.Education;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
@RequiredArgsConstructor
public class EducationRepositoryImp implements IEducationRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Education> educationRowMapper = (re,rowNum)->{
        Education education = new Education();
        education.setId(re.getLong("id"));
        education.setDegree(re.getString("degree"));
        education.setInstitution(re.getString("institution_name"));
        education.setStartDate(re.getDate("start_date").toLocalDate());
        education.setEndDate(re.getDate("end_date").toLocalDate());
        education.setDescription(re.getString("description"));
        education.setPersonalInfoId(re.getLong("personal_info_id"));
        return education;
    };

    @Override
    public Education save(Education education) {
        if(education.getId() == null){
            String sql = "INSERT INTO education (degree, institution_name, start_date, end_date, description, personal_info_id) VALUES (?, ?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(con -> {
                PreparedStatement ps = con.prepareStatement(sql, new String[]{"id"});
                ps.setString(1, education.getDegree());
                ps.setString(2, education.getInstitution());
                ps.setDate(3, java.sql.Date.valueOf(education.getStartDate()));
                ps.setDate(4, java.sql.Date.valueOf(education.getEndDate()));
                ps.setString(5, education.getDescription());
                ps.setLong(6, education.getPersonalInfoId());
                return ps;
            },keyHolder);

            education.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        }else{
            String sql = "UPDATE education SET degree = ?, institution_name = ?, start_date = ?, end_date = ?, description = ?, personal_info_id = ? WHERE id = ?";
            jdbcTemplate.update(sql,
                    education.getDegree(),
                    education.getInstitution(),
                    education.getStartDate(),
                    education.getEndDate(),
                    education.getDescription(),
                    education.getPersonalInfoId(),
                    education.getId());
        }
        return education;
    }

    @Override
    public Optional<Education> findById(Long id) {
        try{
            String sql = "SELECT * FROM education WHERE id = ?";
            Education education = jdbcTemplate.queryForObject(sql, educationRowMapper, id);
            return Optional.ofNullable(education);
        }catch (EmptyResultDataAccessException e){
            return Optional.empty();
        }
    }

    @Override
    public List<Education> findAll() {
        String sql = "SELECT * FROM education";

        return  jdbcTemplate.query(sql, educationRowMapper);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM education WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Education> findByPersonalInfoId(Long personalInfoId) {
        String sql = "SELECT * FROM education WHERE personal_info_id = ?";
        return  jdbcTemplate.query(sql, educationRowMapper, personalInfoId);
    }
}
