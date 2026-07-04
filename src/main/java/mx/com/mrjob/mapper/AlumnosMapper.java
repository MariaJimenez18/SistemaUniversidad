package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.AlumnosDto;


public class AlumnosMapper implements RowMapper<AlumnosDto>{

	//@Override
	public AlumnosDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		AlumnosDto objeto = new AlumnosDto();
		
		objeto.setIdAlumno(rs.getLong("ID_ALUMNO"));
		objeto.setNombre(rs.getString("NOMBRE"));
		objeto.setApellidoP(rs.getString("APELLIDOP"));
		objeto.setApellidoM(rs.getString("APELLIDOM"));
		objeto.setEdad(rs.getInt("EDAD"));
		//objeto.setFechaNacimiento(rs.getDate("FECHA_NACIMIENTO"));
		if (rs.getDate("FECHA_NACIMIENTO") != null) {
            objeto.setFechaNacimiento(
                rs.getDate("FECHA_NACIMIENTO").toLocalDate()
            );
        }
		
		objeto.setTelefono(rs.getString("TELEFONO"));
		//objeto.setSexo(rs.getChar("SEXO"));
		String sexo = rs.getString("SEXO");
        if (sexo != null && !sexo.isEmpty()) {
            objeto.setSexo(sexo.charAt(0));
        }
        
		objeto.setDomicilio(rs.getString("DOMICILIO"));
		objeto.setEmail(rs.getString("EMAIL"));
		//objeto.setFechaCreacion(sr.getTimestamp("FECHA_CREACION"));
		if (rs.getTimestamp("FECHA_CREACION") != null) {
            objeto.setFechaCreacion(
                rs.getTimestamp("FECHA_CREACION").toLocalDateTime()
            );
        }
		objeto.setIdCurso(rs.getLong("ID_CURSO"));
		objeto.setCarrera(rs.getString("CARRERA"));
		return objeto;
	}

}