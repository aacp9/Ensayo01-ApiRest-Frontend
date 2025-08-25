package cl.aacp9.DTO;

import java.util.Date;

import lombok.Data;
@Data
public class OrderReportByStoreDTO {
	private String orderId;
	private String firstNameStaff;
	private String lastNameStaff;
	private String firstNameCustomer;
	private String lastNameCustomer;
	private Date orderDate; //se deja como Date para manipular formato de fecha en la vista
	private Date requiredDate;//se deja como Date para manipular formato de fecha en la vista
	private String orderStatus;
	
	

}
