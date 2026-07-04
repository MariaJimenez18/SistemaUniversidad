package mx.com.mrjob.dto;

import java.time.LocalDate;

public class MaestrosDto {
	private Long idMaestro;
	private String nombre;
	private String apellidoP;
	private String appelidoM;
	private Integer edad;
	private String domicilio;
	private String telefono;
	private String email;
	private LocalDate fechaNacimiento;
	private String puesto;
	private Long salario;
	private String especialidad;
	
	public MaestrosDto() {
		super();
	}
	
	

	public MaestrosDto(Long idMaestro, String nombre, String apellidoP, String appelidoM, Integer edad,
			String domicilio, String telefono, String email, LocalDate fechaNacimiento, String puesto, Long salario,
			String especialidad) {
		super();
		this.idMaestro = idMaestro;
		this.nombre = nombre;
		this.apellidoP = apellidoP;
		this.appelidoM = appelidoM;
		this.edad = edad;
		this.domicilio = domicilio;
		this.telefono = telefono;
		this.email = email;
		this.fechaNacimiento = fechaNacimiento;
		this.puesto = puesto;
		this.salario = salario;
		this.especialidad = especialidad;
	}





	public Long getIdMaestro() {
		return idMaestro;
	}

	public void setIdMaestro(Long idMaestro) {
		this.idMaestro = idMaestro;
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

	public String getAppelidoM() {
		return appelidoM;
	}

	public void setAppelidoM(String appellidoM) {
		this.appelidoM = appellidoM;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public Long getSalario() {
		return salario;
	}

	public void setSalario(Long salario) {
		this.salario = salario;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	

	@Override
	public String toString() {
		return "MaestrosDto [idMaestro=" + idMaestro + ", nombre=" + nombre + ", apellidoP=" + apellidoP
				+ ", apellidoM=" + appelidoM + ", edad=" + edad + ", domicilio=" + domicilio + ", telefono=" + telefono
				+ ", email=" + email + ", fechaNacimiento=" + fechaNacimiento + ", puesto=" + puesto + ", salario="
				+ salario + ", especialidad=" + especialidad + "]";
	}
	
	
	
}
