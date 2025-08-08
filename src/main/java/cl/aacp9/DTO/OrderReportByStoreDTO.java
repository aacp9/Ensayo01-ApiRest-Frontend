package cl.aacp9.DTO;

import java.util.Date;

public class OrderReportByStoreDTO {
	private String orderId;
	private String firstNameStaff;
	private String lastNameStaff;
	private String firstNameCustomer;
	private String lastNameCustomer;
	private Date orderDate; //se deja como Date para manipular formato de fecha en la vista
	private Date requiredDate;//se deja como Date para manipular formato de fecha en la vista
	private String orderStatus;
	
	
	//CONSTRUCTOR
	
	public OrderReportByStoreDTO() {
		super();
	}
	
	public OrderReportByStoreDTO(String orderId, String firstNameStaff, String lastNameStaff, String firstNameCustomer,
			String lastNameCustomer, Date orderDate, Date requiredDate, String orderStatus) {
		super();
		this.orderId = orderId;
		this.firstNameStaff = firstNameStaff;
		this.lastNameStaff = lastNameStaff;
		this.firstNameCustomer = firstNameCustomer;
		this.lastNameCustomer = lastNameCustomer;
		this.orderDate = orderDate;
		this.requiredDate = requiredDate;
		this.orderStatus = orderStatus;
	}

	//GETTER AND SETTER
	
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getFirstNameStaff() {
		return firstNameStaff;
	}
	public void setFirstNameStaff(String firstNameStaff) {
		this.firstNameStaff = firstNameStaff;
	}
	public String getLastNameStaff() {
		return lastNameStaff;
	}
	public void setLastNameStaff(String lastNameStaff) {
		this.lastNameStaff = lastNameStaff;
	}
	public String getFirstNameCustomer() {
		return firstNameCustomer;
	}
	public void setFirstNameCustomer(String firstNameCustomer) {
		this.firstNameCustomer = firstNameCustomer;
	}
	public String getLastNameCustomer() {
		return lastNameCustomer;
	}
	public void setLastNameCustomer(String lastNameCustomer) {
		this.lastNameCustomer = lastNameCustomer;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public Date getRequiredDate() {
		return requiredDate;
	}

	public void setRequiredDate(Date requiredDate) {
		this.requiredDate = requiredDate;
	}

	
	
	

}
