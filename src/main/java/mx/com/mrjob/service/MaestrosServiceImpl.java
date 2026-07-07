package mx.com.mrjob.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.mrjob.dto.AlumnosDto;
import mx.com.mrjob.dto.MaestrosDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.repository.MaestrosRepository;

@Service
public class MaestrosServiceImpl  implements MaestrosService{
	
	@Autowired
	private MaestrosRepository maestrosRepository;

	@Override
	public ResponseDto getMaestros() {
		ResponseDto response = new ResponseDto();
		
		try {
			List<MaestrosDto> maestros = maestrosRepository.getMaestros();
			
			if(maestros != null && !maestros.isEmpty()) {
				response.setCode(1);
				response.setMessage("Registros de maestros obtenidos");
				response.setContent(maestros);
			}
			else {
				response.setCode(-1);
				response.setMessage("No se obtuvieron registros");
			}
		}
		catch (NullPointerException nullPointerException) {
			response.setCode(-10);
			response.setMessage("Algun dato viene nulo");
		}
		catch (Exception exception) {
			response.setCode(-100);
			response.setMessage("Error al consultar los maestros, verifique");
			exception.printStackTrace();
			//response.setMessage(exception.getMessage());
		}
		
		
		return response;
	}
	
	@Override
	public ResponseDto getMaestrosById(Integer idMaestro) {
		// TODO Auto-generated method stub
		return null;
	}

	
	@Override
	public ResponseDto insertMaestro(MaestrosDto maestro) {
		ResponseDto response = new ResponseDto();
		response.setCode(-1);
		response.setMessage("No se insertaron registros");
		
		try {
			
			StringBuilder errores = new StringBuilder();
			
			
			if(maestro.getNombre() == null || maestro.getNombre().trim().isEmpty()){
				errores.append("El nombre es obligatorio.");
			}
			
			if(maestro.getApellidoP() == null || maestro.getApellidoP().trim().isEmpty()) {
				errores.append("El apellido Paterno es obligatorio");				
			}
			
			if(maestro.getAppelidoM() == null || maestro.getAppelidoM().trim().isEmpty()) {
				errores.append("El apellido Materno es obligatorio");
			}
			
			if(maestro.getEdad() == null || maestro.getEdad() <=25) {
				errores.append("La edad debe ser mayor o igual a 25.");
			}
			
			
	        if (errores.length() > 0) {
	            response.setCode(0);
	            response.setMessage(errores.toString());
	            return response;
	        }

	        
	        int registros = maestrosRepository.insertMaestro(maestro);

	        if (registros > 0) {
	            response.setCode(1);
	            response.setMessage("Maestro registrado correctamente.");
	        } else {
	            response.setCode(0);
	            response.setMessage("No se pudo registrar el maestro.");
	        }

	    } catch (Exception e) {
	        response.setCode(-100);
	        response.setMessage("Error al registrar el maestro.");
	        e.printStackTrace();
	    }
		return response;
	}

	@Override
	public ResponseDto updateMaestro(MaestrosDto maestro) {
		ResponseDto response = new ResponseDto();
		response.setCode(-1);
		response.setMessage("No se actualizaron registros");
		StringBuilder registroinvalido = new StringBuilder();
		try {
			if(maestro.getIdMaestro() == null || maestro.getIdMaestro() <=0) {
				registroinvalido.append("El id del Maestro es obligatorio");	
			}
			if(maestro.getNombre() == null || maestro.getNombre().trim().isEmpty()) {
				registroinvalido.append("El nombre del Maestro es obligatorio");
			}
			if(maestro.getApellidoP() == null || maestro.getApellidoP().trim().isEmpty()) {
				registroinvalido.append("El Apellido Paterno del Maestro es obligatorio");
			}
			if(maestro.getAppelidoM() == null || maestro.getAppelidoM().trim().isEmpty()) {
				registroinvalido.append("El Apellido Materno es Obligatorio");
			}
			if(maestro.getEdad()<25) {
				registroinvalido.append("La edad debe ser mayor a 25");
			}

	        if (registroinvalido.length() > 0) {
	            response.setCode(0);
	            response.setMessage(registroinvalido.toString());
	            return response;
	            }
	        Integer updateMaestro = maestrosRepository.updateMaestro(maestro);
	        
	        if(updateMaestro ==1 ) {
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
			exception.printStackTrace();
		}
		
		return response;
	}

	@Override
	public ResponseDto deleteMaestro(MaestrosDto maestro) {
		// TODO Auto-generated method stub
		return null;
	}


	


	
}
