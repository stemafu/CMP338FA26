
public class BinarySearchTree 
<E extends KeyedElementInterface<K>, K extends Comparable<? super K>> 
implements BinarySearchTreeInterface<E, K> {
	
	/*
	 * Each tree will have a root node.
	 * 
	 * If the root node is null, then the tree is empty.
	 * 
	 * We create a variable to store the root of the tree.
	 */
	
	
	private TreeNode<E, K> root;
	
	/*
	 * This constructor is used to create an empty tree.
	 */
	public BinarySearchTree() {
		this.root = null;
	}
	
	
	

	@Override
	public TreeNode<E, K> getRoot() {
		return this.root;
	}

	@Override
	public void setRoot(TreeNode<E, K> root) {
		this.root = root;
	}

	@Override
	public boolean isEmpty() {
		
		return (this.root == null);
	}

	@Override
	public void makeEmpty() {
		this.root = null;
		
	}

	@Override
	public BinarySearchTreeInterface<E, K> copy() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public E find(K key) {
		
		TreeNode<E, K> node = this.findNode(key);
		
		if(node != null) {
			return node.getElement();
		}
		else {
			return null;
		}
	}

	@Override
	public void insert(E element) {
		
		
		
		// We create a new node containing the value to be inserted
		TreeNode<E, K> treeNode = new TreeNode<E, K>(element);
		
		// We check to see if the BST it empty
	
		if (this.root == null) {
			// If the BST is empty, then the new node becomes the root of the tree
			this.root = treeNode;
		}else {
			K key = element.getKey();
			
			
			TreeNode<E, K> currentNode = this.root;
			//TreeNode<E, K> parentNode = null;
			while(currentNode != null) {
				
				//parentNode = currentNode;
				if(key.compareTo(currentNode.getElement().getKey()) < 0) {

					/*currentNode = currentNode.getLeftChild();
					
					if(currentNode == null) {
						parentNode.setLeftChild(treeNode);
					}
					*/
					if(currentNode.getLeftChild() == null) {
						currentNode.setLeftChild(treeNode);
						treeNode.setParent(currentNode);
						break;
					}else {
						currentNode = currentNode.getLeftChild();
					}
					
				}else if (key.compareTo(currentNode.getElement().getKey()) > 0){
					
					
					if(currentNode.getRightChild() == null) {
						currentNode.setRightChild(treeNode);
						treeNode.setParent(currentNode);
						break;
					}else {
						currentNode = currentNode.getRightChild();
					}
					
				}else {
					// This key already exists
				}
				
			}
		}
		
	}

	@Override
	public void delete(K key) throws TreeException {
	
		
		TreeNode<E, K> nodeToBeDeleted = this.findNode(key);
		
		if(nodeToBeDeleted != null) {
			
			this.deleteNode(nodeToBeDeleted);
			
			
		}
		
	}

	@Override
	public int height() {
		
		return height(this.root) ;
	}
	
	
	private int height(TreeNode<E, K> node) {
		// base case
		if(node == null) {
			return 0;
		}
		
		// Compute the depth of the left substree and the right substree
		
		int heightLeft = height(node.getLeftChild());
		
		int heightRight = height (node.getRightChild());
		
		// determine which is the biggest height
		
		return Math.max(heightLeft, heightRight) + 1;
	}

	
	public void inorder() {
		inorder(this.root);
	}
	
	public void preorder() {
		this.preorder(this.root);
	}
	
	public void postorder() {
		postorder(this.root);
	}
	
	private void postorder(TreeNode<E, K> node) {
		
		if(node == null) {
			return;
		}
		
		
		// visit a node's left child
		postorder(node.getLeftChild());
		
		// visit a node's right child
		postorder(node.getRightChild());
		
		//Visit a node
		System.out.print(node.getElement().getKey() + " ");
	}
	
	
	
	private void preorder(TreeNode<E, K> node) {
		
		if(node == null) {
			return;
		}
		
		//Visit a node
		System.out.print(node.getElement().getKey() + " ");
		// visit a node's left child
		preorder(node.getLeftChild());
		
		// visit a node's right child
		preorder(node.getRightChild());
	}
	
	private void inorder(TreeNode<E, K> node) {
		
		if(node == null) {
			return;
		}
		
		
		inorder(node.getLeftChild());
		System.out.print(node.getElement().getKey() + " ");
		
		inorder(node.getRightChild());
	}
	
	@Override
	public boolean isBalanced() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void balance() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	//helper methods
	
	private TreeNode<E, K> findNode(K key){
		
		TreeNode<E, K> currentNode = this.root;
		
		while(currentNode != null) {
			
			K currentNodekey = currentNode.getElement().getKey();
			
			if(key.compareTo(currentNodekey ) == 0) {
				return currentNode;
			}else if(key.compareTo(currentNodekey ) > 0) {
				currentNode = currentNode.getRightChild();
			}else {
				currentNode = currentNode.getLeftChild();
			}
		}
		
		
		return null;
	}
	
	
	
	private boolean isLeafNode(TreeNode<E, K> node) {
		
		return (node.getLeftChild() == null && node.getRightChild() == null);
	}
	
	private void deleteNode(TreeNode<E, K> nodeToBeDeleted) {
		
		
		
		TreeNode<E, K> parent = nodeToBeDeleted.getParent();
		if(this.isLeafNode(nodeToBeDeleted)) {
			
			if(parent == null) {
				this.root = null;
			}else {
				// We have to determine if the node to be deleted is a left child
				// or a right child and delete it accordingly
				if(this.isNodeLeftChildOfParentNode(nodeToBeDeleted, parent)) {
					parent.setLeftChild(null);
					nodeToBeDeleted.setParent(null);
				}else {
					parent.setRightChild(null);
					nodeToBeDeleted.setParent(null);
				}
			}
		} else if (this.nodeOnlyHasLeftChild(nodeToBeDeleted)) {
			
		
			if(parent == null) {
				this.root = nodeToBeDeleted.getLeftChild();
				this.root.setParent(null);
				nodeToBeDeleted.setLeftChild(null);
			}else if (this.isNodeLeftChildOfParentNode(nodeToBeDeleted, parent)){
				parent.setLeftChild(nodeToBeDeleted.getLeftChild());
				nodeToBeDeleted.getLeftChild().setParent(parent);
				
				nodeToBeDeleted.setLeftChild(null);
				nodeToBeDeleted.setParent(null);
			}else {
				parent.setRightChild(nodeToBeDeleted.getLeftChild());
				nodeToBeDeleted.getLeftChild().setParent(parent);
				nodeToBeDeleted.setLeftChild(null);
				nodeToBeDeleted.setParent(null);
			}
		} else if (this.nodeOnlyHasRightChild(nodeToBeDeleted)) {
			
			if(parent == null) {
				this.root = nodeToBeDeleted.getRightChild();
				this.root.setParent(null);
				
				nodeToBeDeleted.setRightChild(null);
				nodeToBeDeleted.setParent(null);
			}else if (this.isNodeLeftChildOfParentNode(nodeToBeDeleted, parent)){
				
				/* If the nodetobedeleted is a left child of the parent, then
				 * then right child of the node to be deleted will the left child
				 * of the parent of the node to be deleted.
				 */
				
				parent.setLeftChild(nodeToBeDeleted.getRightChild());
				nodeToBeDeleted.getRightChild().setParent(parent);
				
				nodeToBeDeleted.setParent(null);
				nodeToBeDeleted.setRightChild(null);
			}else {
				
				TreeNode<E, K> successor = this.findSuccessor(nodeToBeDeleted);
				
				// replace the element of the successor with that one th
				//node to be deleted
				
				nodeToBeDeleted.setElement(successor.getElement());
				
				this.deleteNode(successor);
				
			}
			
		}
		
	}
	
	public TreeNode<E, K> findSuccessor(TreeNode<E, K> node){
		TreeNode<E, K> currentNode = node.getRightChild();
		
		while(currentNode.getLeftChild() != null) {
			currentNode = currentNode.getLeftChild();
		}
		
		return currentNode;
	}
	
	private boolean isNodeLeftChildOfParentNode(TreeNode<E, K> node, 
			TreeNode<E, K> parent) {
		
		/*if(parent.getLeftChild() == node) {
			return truel
		}*/
		
		return (parent.getLeftChild() == node);
	}
	
	
	private boolean nodeOnlyHasLeftChild(TreeNode<E, K> node) {
		
		return node.getLeftChild() != null && node.getRightChild() == null;
	}
	
	
	private boolean nodeOnlyHasRightChild(TreeNode<E, K> node) {
		return node.getLeftChild() == null && node.getRightChild() != null;
	}
	
	public static void main(String [] srgs) {
		
		
		
		BinarySearchTree<Person<Integer>, Integer> bst = new BinarySearchTree<Person<Integer>, Integer> ();
	
		Person<Integer> p1 = new Person<Integer>("One", "One", 1, 56);
		Person<Integer> p2 = new Person<Integer>("two", "two", 21, 40);
		Person<Integer> p3 = new Person<Integer>("three", "three", 22, 62);
		Person<Integer> p4 = new Person<Integer>("p4", "4", 25, 32);
		Person<Integer> p5 = new Person<Integer>("p5", "5", 44, 45);
		Person<Integer> p6 = new Person<Integer>("p6", "6", 46, 70);
		Person<Integer> p7 = new Person<Integer>("p7", "7", 23, 50);
		Person<Integer> p8 = new Person<Integer>("p8", "8", 29, 86);
		
		bst.insert(p1);
		bst.insert(p2);
		bst.insert(p3);
		bst.insert(p4);
		bst.insert(p5);
		bst.insert(p6);
		bst.insert(p7);
		bst.insert(p8);
		
		
		System.out.println(bst.height());
		
		bst.inorder();
		
		System.out.println();
		
		bst.preorder();
		
		
	    System.out.println();
		
		bst.postorder();
	}

}
