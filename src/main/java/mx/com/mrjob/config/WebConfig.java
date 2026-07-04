package mx.com.mrjob.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration //IDENTIFICA QUE NUESTRA CLASE ES DE TIPO CONFIGURACION
@EnableWebMvc //HABILITAR LA PARTE WEB MVC = MODELO VISTA CONTROLADOR
@ComponentScan("mx.com.mrjob") //SIRVE PARA INDICVARLE A SPING QUE SOBRE ESE 
//PAQUETE VA A BUSCAR AQUELLAS CLASES QUE NOSOTROS HAYAMOS
//AFILADO/INTEGRADO A SPRING CON LAS ANOTACIONES
public class WebConfig {
	
	@Bean
	public InternalResourceViewResolver resolver() {
		InternalResourceViewResolver resol = new InternalResourceViewResolver();
		resol.setPrefix("/WEB-INF/views/");
		resol.setSuffix(".jsp");
		return resol;
	}
	public void addResourceHandler(ResourceHandlerRegistry registry) {
		registry
		.addResourceHandler("/resources/**")
		.addResourceLocations("classpath:/resources/");
	}
}


//classpath =C\_users\abarc\eclipse-workspace\SistemaUniversidad\src\main\
