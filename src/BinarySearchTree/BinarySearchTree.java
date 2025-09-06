package BinarySearchTree;


public class BinarySearchTree {
	Node root;
	
	class Node{
		int key;
		Node left,right;
		
		public Node(int val) {
			key = val;
			left = null;
			right = null;
		}
	}
	
	public BinarySearchTree(int data) {
		root = new Node(data);
	}
	
	public BinarySearchTree() {
		root = null;
	}
	
	public void preOrder(Node root) {
		if(root != null) {
			System.out.print(root.key+" ");
			preOrder(root.left);
			preOrder(root.right);
		}
	}
	
	public void InOrder(Node root) {
		if(root != null) {
			InOrder(root.left);
			System.out.print(root.key+" ");
			InOrder(root.right);
		}
	}
	
	public void postOrder(Node root) {
		if(root != null) {
			postOrder(root.left);
			postOrder(root.right);
			System.out.print(root.key+" ");
		}
	}
	
	public void insert(int data) {
		insert(root,data);
	}
	
	public Node insert(Node root,int data) {
		if(root == null) {
			return new Node(data);
		}
		
		if(data<root.key) {
			root.left = insert(root.left,data);
		}
		else {
			root.right = insert(root.right,data);
		}
		
		return root;
	}
	
	public Node Search(Node root, int val) {
		if(root == null || root.key == val) {
			return root;
		}
		if(val<root.key) {
			return Search(root.left,val);
		}
		else {
			return Search(root.right,val);
		}
	}
	
	public void delete(int val) {
		root =  delete(root,val);
	}
	
	public Node delete(Node root,int val){
		if(root == null) {
			System.out.println("\n\t --- Node Not Found --- ");
			return root;
		}
		
		if(val<root.key) {
			root.left = delete(root.left,val);
		}
		else if(val>root.key){
			root.right = delete(root.right,val);
		}
		else {
			if(root.left == null) {
				return root.right; 
			}
			else if(root.right == null){
				return root.left;
			}
			else {
				root.key = SearchMin(root.right);
				root.right = delete(root.right,root.key);
			}
		}
		return root;
	}
	
	public int SearchMin(Node root) {
		while(root.left != null) {
			root = root.left;
		}
		return root.key;
	}
	


}
