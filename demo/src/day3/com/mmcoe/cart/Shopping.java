package day3.com.mmcoe.cart;

public interface Shopping {
	void addToCart(Product p) throws CartException ;
	void checkOut();

}
