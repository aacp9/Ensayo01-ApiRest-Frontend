package cl.aacp9.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.aacp9.DTO.OrderReportByStoreDTO;
@Service
public class OrderServiceImpl implements OrderService {
	@Autowired
	private RestTemplate restTemplate;

	@Override
	public List<OrderReportByStoreDTO> reportListQueryParams(
			String storeIdService, 
			String orderStatusService,
			String orderDateFromService, 
			String orderDateUntilService) {
			
			//OBSERVACIONES: al trabajar parametros se debe concatenar a la URL
			//el formato de concatenación aunque es genérico se puede copiar desde Insomnia
			String url="http://localhost:8081/api/v1/OrderReportByStoreParams?"
					+ "storeId="+storeIdService
					+ "&orderStatus="+orderStatusService
					+ "&orderDateFrom="+orderDateFromService
					+ "&orderDateUntil="+orderDateUntilService;
					    
		ResponseEntity<List<OrderReportByStoreDTO>> response = restTemplate.exchange(
				url, //ruta o url del endpoint proveedor (Backend)
				HttpMethod.GET, //metodo 
				null, //objeto o parametro necesario
				new ParameterizedTypeReference<List<OrderReportByStoreDTO>>(){} //retorno de la respuesta 
				);
		return response.getBody();	
	}

	
}
