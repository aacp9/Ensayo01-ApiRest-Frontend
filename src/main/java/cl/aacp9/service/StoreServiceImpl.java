package cl.aacp9.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.aacp9.DTO.StoreDTO;
@Service
public class StoreServiceImpl implements StoreService {
	@Autowired
	private RestTemplate restTemplate;
	
	@Override
	public List<StoreDTO> findAll() {
		ResponseEntity<List<StoreDTO>> response = restTemplate.exchange(
				"http://localhost:8081/api/v1/stores", //ruta o url del endpoint proveedor (Backend)
				HttpMethod.GET, //metodo 
				null, //objeto o parametro necesario
				new ParameterizedTypeReference<List<StoreDTO>>(){} //retorno de la respuesta 
				);
		return response.getBody();	
	}

}
