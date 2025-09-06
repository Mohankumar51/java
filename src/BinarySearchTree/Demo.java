package BinarySearchTree;

public class Demo {
	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree(50);
		bst.insert(20);
		bst.insert(70);
		bst.insert(10);
		bst.insert(60);
		bst.insert(90);
		bst.insert(80);
		bst.insert(55);
		bst.insert(75);
		
		if(bst.Search(bst.root, 100)==null) {
			System.out.println("Not Found");
		}
		else {
			System.out.println("Found");
		}
		
//		bst.preOrder(bst.root);
//		System.out.println();
		bst.InOrder(bst.root);
//		System.out.println();
//		bst.postOrder(bst.root);s
		bst.delete(50);

		System.out.print("\nAfter Deletion :  ");
		bst.InOrder(bst.root);
		
	}

}
