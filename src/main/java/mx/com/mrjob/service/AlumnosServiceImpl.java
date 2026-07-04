package mx.com.mrjob.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.com.mrjob.dto.AlumnosDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.AlumnosRepository;


//Se maneja la logica del negocio
//Validaciones
//Si el correo no es nulo, no es vacio
//Si es menor que, mayor que, si es un valor especifico
//El usuario no puede ser borrado ya que tiene ventas realizadas
@Service
public class AlumnosServiceImpl implements AlumnosService {

	@Autowired
	private AlumnosRepository alumnosRepository;
	
	
	//@Override
	public ResponseDto getAlumnos() {
		ResponseDto response = new ResponseDto();
		
		try {
			List<AlumnosDto> alumnos = alumnosRepository.getAlumnos();
			
			if(alumnos != null && !alumnos.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de alumnos obtenidos");
				response.setContent(alumnos);
			}
			else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron alumnos");
			}
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los alumnos, verifique");
			exception.printStackTrace();
		}
		
		
		return response;
	}
	
	//@Override
	public ResponseDto getAlumnosById(Integer idAlumno) {
		ResponseDto response = new ResponseDto();
		
		try {
			List<AlumnosDto> alumnos = alumnosRepository.getAlumnos();
			
			if(alumnos != null && !alumnos.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de alumnos obtenidos");
				response.setContent(alumnos);
			}
			else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron alumnos");
			}
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los alumnos, verifique");
		}
		
		
		return response;
	}


	//@Override
	public ResponseDto insertAlumno(AlumnosDto alumno) {
		ResponseDto response = new ResponseDto();
		response.setCode(-1);
		response.setMessage("No se insertaron registros");
		
		try {
			
			if(alumno.getNombre() ==null || alumno.getNombre().trim().isEmpty()) {
				response.setCode(0);
				response.setMessage("El nombre es obligatorio");
				return response;
			}
			
			if(alumno.getEmail().length()>100){
				response.setCode(-1);
	        	response.setMessage("El email es mayor a 100 posiciones");
				return response;
			}
				
				if(alumno.getSexo()!='M' && alumno.getSexo() != 'F') {
					response.setCode(0);
		        	response.setMessage("El sexo debe ser M  o F");
		        	return response;
				
			}
				if(alumno.getEdad()<18){
					response.setCode(0);
					response.setMessage("El alumno debe ser mayor de edad");
					return response;
				}
	        Integer insertResponse = alumnosRepository.insertAlumno(alumno);
	        
	        if(insertResponse ==1 ) {
	        	response.setCode(1);
	        	response.setMessage("Se inserto correctamente");
	        }
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("No se pudo insertar por algun valor nulo");
			nullPointerException.printStackTrace();
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al insertar los alumnos, verifique");
			exception.printStackTrace();
		}

		return response;
	}


	//@Override
	public ResponseDto updateAlumno(AlumnosDto alumno) {
		ResponseDto response = new ResponseDto();
		response.setCode(-1);
		response.setMessage("No se actualizaron registros");
		StringBuilder stringBuilder = new StringBuilder();
		try {
	       
	        //Validar Id
	        if(alumno.getIdAlumno() == null || alumno.getIdAlumno() <=0) {
	        	response.setCode(0);
	        	response.setMessage("El Id del Alumno es obligatorio");
	        	stringBuilder.append("El Id del Alumno es obligatorio");
	        	return response;
	        }
	        
	        //nombre
	        if(alumno.getNombre() == null || alumno.getNombre().trim().isEmpty()) {
	        	response.setCode(0);
	        	response.setMessage("El nombre es obligatorio");
	        	return response;
	        }
	        
	        //Validar email
	        if(alumno.getEmail() == null || alumno.getEmail().trim().isEmpty()) {
	        	response.setCode(0);
	        	response.setMessage("El email es obligatorio");
	        	return response;
	        }
	        
	        if(alumno.getEmail().length()>100) {
	        	response.setCode(0);
	        	response.setMessage("El email no puede exceder los 100 caracteres");
	        	return response;
	        }
	        
	        if(alumno.getSexo() != 'M' && alumno.getSexo() != 'F') {
	        	response.setCode(0);
	        	response.setMessage("El sexo debe ser M o F");
	        	return response;
	        }
	        
	        if(alumno.getEdad()<18) {
	        	response.setCode(0);
	        	response.setMessage("La edad debe ser mayor o igual a 18");
	        	return response;
	        }
	        
	        Integer updateResponse = alumnosRepository.insertAlumno(alumno);
	        
	        if(updateResponse ==1 ) {
	        	response.setCode(1);
	        	response.setMessage("Se actualizo correctamente");
	        }
	        else {
	        	response.setCode(0);
	        	response.setMessage("No se encontro el alumno");
	        }
	         
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("No se pudo actualizar por algun valor nulo");
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al actualizar los alumnos, verifique");
		}

		return response;
	}


	//@Override
	public ResponseDto deleteAlumno(AlumnosDto alumno) {
		ResponseDto response = new ResponseDto();
		response.setCode(-1);
		response.setMessage("No se eliminaron registros");
		
		AlumnosDto alumnos = null;
		try {
	        Integer deleteResponse = alumnosRepository.deleteAlumno(alumno);
	        
	        if(deleteResponse ==1 ) {
	        	alumnos = new AlumnosDto();
	        	alumnos = new AlumnosDto();
	        	
	        	response.setCode(1);
	        	response.setMessage("Se elimino correctamente");
	        }
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("No se pudo eliminar por algun valor nulo");
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al eliminar los alumnos, verifique");
		}

		return response;
	}


	
	
	

}
