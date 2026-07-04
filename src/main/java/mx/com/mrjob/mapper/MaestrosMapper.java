package mx.com.mrjob.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.mrjob.dto.MaestrosDto;

public class MaestrosMapper implements RowMapper<MaestrosDto> {

	//@Override
	public MaestrosDto mapRow(ResultSet rs, int rowNum) throws SQLException {
		MaestrosDto objeto = new MaestrosDto();
		objeto.setIdMaestro(rs.getLong("ID_MAESTRO"));
		objeto.setNombre(rs.getString("NOMBRE"));
		objeto.setApellidoP(rs.getString("APELLIDOP"));
		objeto.setAppelidoM(rs.getString("APPELIDOM"));
		objeto.setEdad(rs.getInt("EDAD"));
		objeto.setDomicilio(rs.getString("DOMICILIO"));
		objeto.setTelefono(rs.getString("TELEFONO"));
		objeto.setEmail(rs.getString("EMAIL"));
		if (rs.getDate("FECHA_NACIMIENTO") != null) {
            objeto.setFechaNacimiento(
                rs.getDate("FECHA_NACIMIENTO").toLocalDate()
            );
        }
		objeto.setPuesto(rs.getString("PUESTO"));
		objeto.setSalario(rs.getLong("SALARIO"));
		objeto.setEspecialidad(rs.getString("ESPECIALIDAD"));
		return objeto;
		
	}
	

}
