package day3.com.mmcoe.cart;

public class BinaryTree {
	private class Node{
		private int data;
		public Node left,right;
		
		public Node(int data) {
			this.data = data;
		}
		
		public int getData() {
			return this.data;
		}
		
	}
	
private Node root;

public Node getRoot() {
	return root;
}

public void add(int data) {
	Node n=new Node(data);
	if(root==null) {
		root=n;
	}else {
	
	Node t=root;
	
   while(true) {
	   if(t.getData()==data) {
		   break;
		   
	   }else if(t.getData()<data) {
		   if(t.right==null) {
			   t.right=n;
			   break;
		   }else {
			   t=t.right;
		   }
		   
		   
	   }else {
		   if(t.left==null) {
			   t.left=n;
			   break;
		   }else {
			   t=t.left;
		   }
		   
	   }
   }
	
	
}
	System.out.println(data);
}

public void preorder(Node r) {
	if(r==null) return;
	System.out.println(r.getData());
	
	r=r.left;
	r=r.right;
	
	
}

public void inorder(Node r) {
	if(r==null) return ;
	r=r.left;
	System.out.println(r.getData());
	r=r.right;
}

public void postorder(Node r) {
	if(r==null) return;
	
	r=r.left;
	r=r.right;
	System.out.println(r.getData());
}

}
