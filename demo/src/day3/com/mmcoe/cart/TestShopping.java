package day3.com.mmcoe.cart;

public class TestShopping {
	public static void main(String[] args) {
		Product p=new Product("books",200);
		Product p2=new Product("bottle",189.00);
		Product p3=new Product("snacks",120);
		Shopping cart=CartFactory.newcart();
		
		try {
			cart.addToCart(p);
			cart.addToCart(p2);
			cart.addToCart(p3);
			cart.addToCart(p3);
			cart.addToCart(p2);
			cart.addToCart(p);
		} catch (CartException e) {
			// TODO Auto-generated catch block
			System.out.println(e);
		}
		
		cart.checkOut();
		
	}

}
