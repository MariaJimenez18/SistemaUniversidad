package mx.com.mrjob.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import mx.com.mrjob.dto.MaestrosDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.service.MaestrosService;

@Controller
@RequestMapping("maestros")
public class MaestrosController {
	
	@Autowired
	private MaestrosService maestrosService;
	
	@ResponseBody
	@RequestMapping(value="/getMaestros", method=RequestMethod.GET, produces="application/json")
	public ResponseEntity<ResponseDto> getMaestros(){
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = maestrosService.getMaestros();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response,httpHeaders,HttpStatus.OK);
	}
	
	@ResponseBody  // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value="/getMaestrosById/id", method=RequestMethod.GET,produces="application/json")
	public ResponseEntity <  ResponseDto >  getMaestrosById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = (ResponseDto) maestrosService.getMaestros();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
	return new ResponseEntity <ResponseDto> (response, httpHeaders, HttpStatus.OK);	
	}
	
	
	@ResponseBody
	@RequestMapping(value="/insertMaestro", method=RequestMethod.POST,produces="application/json")
	public ResponseEntity<ResponseDto> insertMaestro(@RequestBody MaestrosDto nuevoMaestro){
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = maestrosService.insertMaestro(nuevoMaestro);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response,httpHeaders,HttpStatus.OK);
		
	}
	@ResponseBody
	@RequestMapping(value="/updateMaestro", method=RequestMethod.PUT,produces="application/json")
	public ResponseEntity<ResponseDto> updateMaestro(@RequestBody MaestrosDto nuevoMaestro){
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = maestrosService.updateMaestro(nuevoMaestro);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response,httpHeaders,HttpStatus.OK);
		
	}
	@ResponseBody
	@RequestMapping(value="/deleteMaestro", method=RequestMethod.DELETE,produces="application/json")
	public ResponseEntity<ResponseDto> deleteMaestro(@RequestBody MaestrosDto nuevoMaestro){
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = maestrosService.deleteMaestro(nuevoMaestro);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response,httpHeaders,HttpStatus.OK);
		
	}

}
