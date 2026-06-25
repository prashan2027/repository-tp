package day3.com.mmcoe.cart;

public class TestLinkedList {
	
	public static void main(String[] args) {
		LinkedList<Integer> ll=new LinkedList<Integer>();
		 ll.add(20);
		 ll.add(30);
		 ll.add(40);
		 ll.add(50);
		 ll.add(60);
		 ll.add(70);
		 
		 
		 ll.insert(3,45);
		 ll.insert(0,10);
		 ll.print();
		 
		 ll.insert(10, 100);
		 
		 System.out.println("=============================================================");
		 ll.print();


	}

}
