package day3.com.mmcoe.cart;

public class Stack {
	
	private int size;
	private int[] arr;
	private int top;
	
	public Stack(int size) {
		this.arr=new int[size];
		this.top=-1;
		this.size=size;
	}
	
	public void add(int data) {
		top++;
		if(top==size) {
			throw new IllegalArgumentException("Stack is overflow(full)");
		}
		
		arr[top]=data;
		
	}
	
	public int getTop() {
		if(top==-1) {
			throw new IllegalArgumentException("stack is empty");
		}
		return arr[top];
	}
	
	public int pop()
	{
		if(top==-1) {
			throw new IllegalArgumentException("stack is empty");
		}
		
		int temp=arr[top];
		arr[temp]=0;
		top--;
		return temp;
	}
	

}
