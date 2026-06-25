package day3.com.mmcoe.cart;

public class ShoppingCart  implements Shopping{
	private LinkedList<Product> items;
	private double total;
	private int idx;

	public ShoppingCart() {
		this.items=new LinkedList<Product>();
		this.total = 0.0;
		this.idx = 0;
	}

	public void addToCart(Product p) throws CartException {
		if (items.getSize()==5) {
			throw new CartException();
		} else {
//			items[idx++] = p;
//			total += p.getPrice();
			items.add(p);
			total+=p.getPrice();
		}
	}

	public void checkOut() {
//		for (int i = 0; i < idx; i++) {
//			System.out.println(items[i]);
//		}
		
		items.print();
		System.out.println("Cart total is :" + total);

	}

}
