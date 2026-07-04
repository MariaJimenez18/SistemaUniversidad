package mx.com.mrjob.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import mx.com.mrjob.dto.AlumnosDto;
import mx.com.mrjob.mapper.AlumnosMapper;


//Para consultas a base de datos

//Aqui no hay validaciones, ni nada que no sean consultas a bd
@Repository
public class AlumnosRepositoryImpl implements AlumnosRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	//@Override
	public List<AlumnosDto> getAlumnos() {
		
		return jdbcTemplate.query("SELECT * FROM ALUMNOS", new AlumnosMapper());
	}

	
	//@Override
	public AlumnosDto getAlumnoById(Integer idAlumno) {
		return jdbcTemplate.queryForObject("SELECT * FROM ALUMNOS WHERE ID_ALUMNO = ?", new Object[] {idAlumno},
				new AlumnosMapper());
	}

	//@Override
	public Integer insertAlumno(AlumnosDto alumno) {
		return jdbcTemplate.update("INSERT INTO ALUMNOS(ID_ALUMNO,NOMBRE,ID_CURSO) VALUES (SEQ_ALUMNOS.NEXTVAL,?,?)",
				//alumno.getIdAlumno(),
				//alumno.getIdCurso());
				new Object[] {alumno.getNombre(), alumno.getIdCurso()}  );
	
				
	}

	//@Override
	public Integer updateAlumno(AlumnosDto alumno) {
		return jdbcTemplate.update("UPDATE ALUMNOS SET NOMBRE = ?, ID_CURSO = ? WHERE ID_ALUMNO = ?", 
				new Object[] {alumno.getNombre(), alumno.getIdCurso(), alumno.getIdAlumno()}  );
	}

	//@Override
	public Integer deleteAlumno(AlumnosDto alumno) {
		return jdbcTemplate.update("DELETE FROM ALUMNOS WHERE ID_ALUMNO = ?", 
				new Object[] {alumno.getIdAlumno()}  );
	}

}
