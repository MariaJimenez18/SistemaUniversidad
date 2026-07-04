package mx.com.mrjob.service;

import mx.com.mrjob.dto.MaestrosDto;
import mx.com.mrjob.dto.ResponseDto;

public interface MaestrosService {
	
	public ResponseDto getMaestros();
	public ResponseDto getMaestrosById(Integer idMaestro);
	public ResponseDto insertMaestro(MaestrosDto maestro);
	public ResponseDto updateMaestro(MaestrosDto maestro);
	public ResponseDto deleteMaestro(MaestrosDto maestro);

}
