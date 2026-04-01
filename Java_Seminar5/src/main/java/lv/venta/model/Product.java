package lv.venta.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class Product {
	@Setter(value = AccessLevel.NONE)
	private long id;
	private String title;
	private float price;
	private int quantity;
	private String description;
	private ProductType productType;
	
	private static long counter = 0;
	
	public Product(String inputTitle, float inputPrice, int inputQuantity, String inputdescription, ProductType inputProductType) {
		setTitle(inputTitle);
		setDescription(inputdescription);
		setPrice(inputPrice);
		setQuantity(inputQuantity);
		setProductType(inputProductType);
		id = counter++;
	}
	
}
