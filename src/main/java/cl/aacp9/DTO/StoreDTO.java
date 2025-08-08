package cl.aacp9.DTO;

public class StoreDTO {
	private Long storeId;
	private String storeName;
	
	
	//CONSTRUCTOR
	public StoreDTO(Long storeId, String storeName) {
		super();
		this.storeId = storeId;
		this.storeName = storeName;
	}


	public StoreDTO() {
		super();
	}

	//GETTER AND SETTER

	public Long getStoreId() {
		return storeId;
	}


	public void setStoreId(Long storeId) {
		this.storeId = storeId;
	}


	public String getStoreName() {
		return storeName;
	}


	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	
	
	
	
	
}
