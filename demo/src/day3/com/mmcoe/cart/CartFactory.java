package day3.com.mmcoe.cart;

public final class CartFactory {
	
	private CartFactory() {
		
	}
	
	public static Shopping newcart() {
		return new ShoppingCart();
	}

}
