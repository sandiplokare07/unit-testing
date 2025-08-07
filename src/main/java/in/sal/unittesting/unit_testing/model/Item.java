package in.sal.unittesting.unit_testing.model;

public class Item
{
	private int id;
	private String name;
	private int price;
	private int quntity;
	
	public Item(int id, String name, int price, int quntity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quntity = quntity;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setQuntity(int quntity) {
		this.quntity = quntity;
	}
	
	public String toString()
	{
		return String.format("Item[%d,%s,%d,%d]", id,name,price,quntity);
	}
}
