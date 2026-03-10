import java.util.Stack;

public class TreeTraversal {

	public static void main(String[] args) {
		Node root=new Node(1);
		Node n2=new Node(2);
		Node n3=new Node(3);
		Node n4=new Node(4);
		Node n5=new Node(5);
		
		root.left=n2;
		root.right=n3;
		n2.left=n4;
		n2.right=n5;
		
		System.out.println("In Order Traversal :");
		inOrderTraversal(root);
		System.out.println("\n\nPre Order Traversal :");
		preOrderTraversal(root);
		System.out.println("\n\nPost Order Traversal :");
		postOrderTraversal(root);
		
		
		System.out.println("\n\nIn order Stack :");
		inOrderStack(root);
		System.out.println("\n\nPre order Stack :");
		preOrderStack(root);
		System.out.println("\n\nPost order Stack :");
		postOrderStack(root);
	
	}
	public static void inOrderStack(Node root){
		if(root == null) {
			return ;
		}
		Stack<Node> stack=new Stack<>();
		Node current=root;
		
		while(current != null || !stack.isEmpty()) {
			while(current != null) {
				stack.push(current);
				current=current.left;
			}
			current=stack.pop();
			System.out.print(current.data+" ");
			current=current.right;
		}
	}
	public static void preOrderStack(Node root) {
		if(root == null) {
			return ;
		}
		Stack<Node> stack=new Stack<>();
		Node current=root;
				
		while(current != null || ! stack.isEmpty()) {
			while(current!= null) {
				stack.push(current);
				System.out.print(current.data+" ");
				current=current.left;
			}
			current=stack.pop();
			current=current.right;
		}
	}

	public static void postOrderStack(Node root) {
		if(root == null) {
			return ;
		}
		Stack<Node> stack=new Stack<>();
		Node current=root;
		Node alreadyVisited=null;
		
		while(current != null || !stack.isEmpty()) {
			if(current != null) {
				stack.push(current);
				current=current.left;
			}
			else {
				Node parentOfNull=stack.peek();
				if(parentOfNull.right != null && alreadyVisited != parentOfNull.right) {
					current=parentOfNull.right;
				}
				else {
					System.out.print(parentOfNull.data+" ");
					alreadyVisited=stack.pop();
				}
			}
		}
	}
		
	public static void inOrderTraversal(Node root) {
		if(root==null) {
			return;
		}
		inOrderTraversal(root.left);		
		System.out.print(root.data+" ");
		inOrderTraversal(root.right);
		
		}
	
	
	public static void preOrderTraversal(Node root) {
		if(root==null) {
			return;
		}
		
		System.out.print(root.data+" ");
		preOrderTraversal(root.left);
		preOrderTraversal(root.right);
		
		}
	
	
	public static void postOrderTraversal(Node root) {
		if(root==null) {
			return;
		}

		
			postOrderTraversal(root.left);
			postOrderTraversal(root.right);
		System.out.print(root.data+" ");

		
		}
		
}

class Node{
	int data;
	Node left;
	Node right;
	
	Node(int data){
		this.data=data;
	}
}
//recursive easy
