package mx.com.mrjob.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AlumnosDto {

	private Long idAlumno;
	private String nombre;
	private String apellidoP;
	private String apellidoM;
	private Integer edad;
	private LocalDate fechaNacimiento;
	private String telefono;
	private char sexo;
	private String domicilio;
	private String email;
	private LocalDateTime fechaCreacion;
	private Long idCurso;
	private String carrera;

	public AlumnosDto() {
		super();
	}
	
	public AlumnosDto(Long idAlumno, String nombre, String apellidoP, String apellidoM, Integer edad,
			LocalDate fechaNacimiento, String telefono, char sexo, String domicilio, String email,
			LocalDateTime fechaCreacion, Long idCurso, String carrera) {
		super();
		this.idAlumno = idAlumno;
		this.nombre = nombre;
		this.apellidoP = apellidoP;
		this.apellidoM = apellidoM;
		this.edad = edad;
		this.fechaNacimiento = fechaNacimiento;
		this.telefono = telefono;
		this.sexo = sexo;
		this.domicilio = domicilio;
		this.email = email;
		this.fechaCreacion = fechaCreacion;
		this.idCurso = idCurso;
		this.carrera = carrera;
	}

	public Long getIdAlumno() {
		return idAlumno;
	}

	public void setIdAlumno(Long idAlumno) {
		this.idAlumno = idAlumno;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidoP() {
		return apellidoP;
	}

	public void setApellidoP(String apellidoP) {
		this.apellidoP = apellidoP;
	}

	public String getApellidoM() {
		return apellidoM;
	}

	public void setApellidoM(String apellidoM) {
		this.apellidoM = apellidoM;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Long getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Long idCurso) {
		this.idCurso = idCurso;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	@Override
	public String toString() {
		return "AlumnosDto [idAlumno=" + idAlumno + ", nombre=" + nombre + ", apellidoP=" + apellidoP + ", apellidoM="
				+ apellidoM + ", edad=" + edad + ", fechaNacimiento=" + fechaNacimiento + ", telefono=" + telefono
				+ ", sexo=" + sexo + ", domicilio=" + domicilio + ", email=" + email + ", fechaCreacion="
				+ fechaCreacion + ", idCurso=" + idCurso + ", carrera=" + carrera + "]";
	}


}
