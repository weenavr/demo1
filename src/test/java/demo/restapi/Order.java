package demo.restapi;

public class Order {
	
	int id;
    int customerId;
    int bookId;
    int quantity;
    String status;
    
    public Order() {
    	
    }

	public Order(int id, int customerId, int bookId, int quantity, String status) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.bookId = bookId;
		this.quantity = quantity;
		this.status = status;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}