package day3.com.mmcoe.cart;

public class LinkedList<T> {
	private class Node<T> {

		private T data;
		public Node next;

		public Node(T data) {
			this.data = data;
		}

		public T getData() {
			return data;
		}

	}

	private Node head, last;
	private int size;
	
	public int getSize() {
		return this.size;
	}

	public void add(T data) {
		Node n = new Node(data);
		if (head == null) {
			head = n;
			last = n;
		} else {
			last.next = n;
			last = n;
		}
		size++;
	}

	public void print() {
		if (head == null) {
			System.out.println("ll is empty");
			
		} else {
			Node temp = head;

			while (temp != null) {
				System.out.println(temp.getData());
				temp = temp.next;
			}
		}
	}

	public void insert(int idx, T data) {

		if (idx > size) {
			throw new IllegalArgumentException("Index out of bounds");
		}
		Node temp = head;
		Node n = new Node(data);

		while (temp != null && idx > 1) {
			temp = temp.next;
			idx--;

		}

		if (temp == head) {
			n.next = head;
			head = n;
		} else {
			n.next = temp.next;
			temp.next = n;

		}
		size++;

	}

	public void remove(int i) {

		if (i > size) {
			throw new IllegalArgumentException("out of Bound Exception");
		}

		Node temp = head;
		Node pre = null;
		while (temp != null && i > 0) {
			pre = temp;
			temp = temp.next;
			i--;
		}

		if (pre == null) {
			head = head.next;
		} else {
			pre.next = temp.next;
			if (temp.next == null)
				last = pre;
		}
		size--;
	}

}
