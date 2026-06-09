package com.aaronlopez.my_portfolio_backend.repository;

import com.aaronlopez.my_portfolio_backend.model.Experience;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.NullValueInNestedPathException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
@RequiredArgsConstructor
public class ExperienceRepositoryImpl implements IExperienceRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Experience> experienceRowMapper = (rs, rowNum) -> {
        Experience experience = new Experience();
        experience.setId(rs.getLong("id"));
        experience.setCompanyName(rs.getString("company_name"));
        experience.setJobTitle(rs.getString("job_title"));
        experience.setStartDate(rs.getDate("start_date").toLocalDate());
        experience.setEndDate(rs.getDate("end_date").toLocalDate());
        experience.setDescription(rs.getString("description"));
        experience.setPersonalInfoId(rs.getLong("personal_info_id"));
        return experience;
    };

    @Override
    public List<Experience> findAll() {
        String sql = "SELECT * FROM experiences";
        return jdbcTemplate.query(sql,experienceRowMapper);
    }

    @Override
    public Optional<Experience> findById(Long id) {
       try{
           String sql = "SELECT * FROM experiences WHERE id = ?";
           Experience experience = jdbcTemplate.queryForObject(sql, experienceRowMapper, id);
           return Optional.ofNullable(experience);
       }catch (EmptyResultDataAccessException e){
              return Optional.empty();
       }
    }

    @Override
    public Experience save(Experience experience) {
        if(experience.getId() == null){
            String sql = "INSERT INTO experiences (company_name, job_title, start_date, end_date, description, personal_info_id) VALUES (?, ?, ?, ?, ?, ?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(con -> {
                var ps = con.prepareStatement(sql, new String[]{"id"});
                ps.setString(1, experience.getCompanyName());
                ps.setString(2, experience.getJobTitle());
                ps.setDate(3, java.sql.Date.valueOf(experience.getStartDate()));
                ps.setDate(4, java.sql.Date.valueOf(experience.getEndDate()));
                ps.setString(5, experience.getDescription());
                ps.setLong(6, experience.getPersonalInfoId());
                return ps;
            }, keyHolder);
            experience.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        }else{
            String sql = "UPDATE experiences SET company_name = ?, job_title = ?, start_date = ?, end_date = ?, description = ?, personal_info_id = ? WHERE id = ?";
            jdbcTemplate.update(sql,
                    experience.getCompanyName(),
                    experience.getJobTitle(),
                    experience.getStartDate(),
                    experience.getEndDate(),
                    experience.getDescription(),
                    experience.getPersonalInfoId(),
                    experience.getId());
        }
        return experience;
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM experiences WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Experience> findByPersonalInfoId(Long personalInfoId) {
        String sql = "SELECT * FROM experiences WHERE personal_info_id = ?";
        return jdbcTemplate.query(sql, experienceRowMapper, personalInfoId);
    }
}
