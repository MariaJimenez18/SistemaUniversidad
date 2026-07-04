package mx.com.mrjob.repository;

import java.util.List;


import mx.com.mrjob.dto.MaestrosDto;

public interface MaestrosRepository {
	public List<MaestrosDto> getMaestros();
	public MaestrosDto getMaestroById(Integer idMaestro);
	public Integer insertMaestro(MaestrosDto maestro);
	public Integer updateMaestro(MaestrosDto maestro);
	public Integer deleteMaestro(MaestrosDto idMaestro);
	
}