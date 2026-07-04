package mx.com.mrjob.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.com.mrjob.dto.MaestrosDto;
import mx.com.mrjob.mapper.MaestrosMapper;

@Repository
public class MaestrosRepositoryImpl implements MaestrosRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public List<MaestrosDto> getMaestros() {
		return jdbcTemplate.query("SELECT * FROM MAESTRO", new MaestrosMapper());
		
//		        String sql = "SELECT ID_MAESTRO, NOMBRE, APELLIDOP, APPELIDOM, EDAD, "
//		                + "DOMICILIO, TELEFONO, EMAIL, FECHA_NACIMIENTO, "
//		                + "PUESTO, SALARIO, ESPECIALIDAD "
//		                + "FROM MAESTRO";
//
//		        return jdbcTemplate.query(sql, new MaestrosMapper());
	}
	

	@Override
	public MaestrosDto getMaestroById(Integer idMaestro) {
		return jdbcTemplate.queryForObject("SELECT * FROM MAESTRO WHERE ID_MAESTRO = ?",
                new Object[] { idMaestro },
                new MaestrosMapper());
		
//		String sql = "SELECT ID_MAESTRO, NOMBRE, APELLIDOP, APPELIDOM, EDAD, "
//                + "DOMICILIO, TELEFONO, EMAIL, FECHA_NACIMIENTO, "
//                + "PUESTO, SALARIO, ESPECIALIDAD "
//                + "FROM MAESTRO WHERE ID_MAESTRO = ?";
//
//        return jdbcTemplate.queryForObject(
//                sql,
//                new Object[] { idMaestro },
//                new MaestrosMapper());
    }

	@Override
	public Integer insertMaestro(MaestrosDto maestro) {
//		return jdbcTemplate.update(
//                "INSERT INTO MAESTRO (ID_MAESTRO, NOMBRE) VALUES (SEQ_MAESTROS.NEXTVAL, ?, ?)",
//                maestro.getNombre(),
//                maestro.getIdMaestro());
		
		
		String sql = "INSERT INTO MAESTRO "
                + "(ID_MAESTRO, NOMBRE, APELLIDOP, APPELIDOM, EDAD, DOMICILIO, "
                + "TELEFONO, EMAIL, FECHA_NACIMIENTO, PUESTO, SALARIO, ESPECIALIDAD) "
                + "VALUES "
                + "(SEQ_MAESTROS.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                maestro.getNombre(),
                maestro.getApellidoP(),
                maestro.getAppelidoM(),
                maestro.getEdad(),
                maestro.getDomicilio(),
                maestro.getTelefono(),
                maestro.getEmail(),
                java.sql.Date.valueOf(maestro.getFechaNacimiento()),
                maestro.getPuesto(),
                maestro.getSalario(),
                maestro.getEspecialidad());
    }

	@Override
	public Integer updateMaestro(MaestrosDto maestro) {
		return jdbcTemplate.update(
                "UPDATE MAESTRO SET NOMBRE = ?, ID_MAESTRO = ? WHERE ID_MAESTRO = ?",
                maestro.getNombre(),
                maestro.getIdMaestro());
		
//		String sql = "UPDATE MAESTRO SET "
//                + "NOMBRE = ?, "
//                + "APELLIDOP = ?, "
//                + "APPELIDOM = ?, "
//                + "EDAD = ?, "
//                + "DOMICILIO = ?, "
//                + "TELEFONO = ?, "
//                + "EMAIL = ?, "
//                + "FECHA_NACIMIENTO = ?, "
//                + "PUESTO = ?, "
//                + "SALARIO = ?, "
//                + "ESPECIALIDAD = ? "
//                + "WHERE ID_MAESTRO = ?";
//
//        return jdbcTemplate.update(sql,
//                maestro.getNombre(),
//                maestro.getApellidoP(),
//                maestro.getAppelidoM(),
//                maestro.getEdad(),
//                maestro.getDomicilio(),
//                maestro.getTelefono(),
//                maestro.getEmail(),
//                java.sql.Date.valueOf(maestro.getFechaNacimiento()),
//                maestro.getPuesto(),
//                maestro.getSalario(),
//                maestro.getEspecialidad(),
//                maestro.getIdMaestro());
	}

	@Override
	public Integer deleteMaestro(MaestrosDto idMaestro) {
		return jdbcTemplate.update("DELETE FROM MAESTRO WHERE ID_MAESTRO = ?", 
				new Object[] {idMaestro.getIdMaestro()}  );
		
//		String sql = "DELETE FROM MAESTRO WHERE ID_MAESTRO = ?";
//
//        return jdbcTemplate.update(sql, idMaestro);
	}
	

	

}
