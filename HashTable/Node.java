/**
 * 
 * This is the node that will be used for all <b>elements</b> being added to a linked list.
 * 
 * @author Sameh Fakhouri
 *
 * @param <E>	This parameter is a generic for the type of <b>elements</b> that will be stored in 
 * 				the linked list.
 */
public class Node<E> {

	private E element;
	private Node<E> next;

	
	/**
	 * Constructor LinkedListNode class. This constructor initializes the next pointer
	 * to <code>null</code>.
	 * 
	 * @param	element	This is the element <b>Object</b> held by the LinkedListNode.
	 */
	public Node(E element) {
		super();
		this.element = element;
		this.next = null;
	}

	/**
	 * Getter method to obtain a reference to the <b>Object</b> held by the LinkedListNode.
	 * 
	 * @return	The <b>Object</b> held by the Node.
	 */
	public E getElement() {
		return element;
	}
	
	/**
	 * Setter method to set the reference to the <b>Object</b> held by the LinkedListNode.
	 * 
	 * @param	element	The reference to the <b>Object</b> to be held by the LinkedListNode.
	 */
	public void setElement(E element) {
		this.element = element;
	}
	
	/**
	 * Getter method to obtain a reference to the next LinkedListNode in the Linked List.
	 * 
	 * @return	The next LinkedListNode in the Linked List.
	 */
	public Node<E> getNext() {
		return next;
	}
	
	/**
	 * Setter method to set the reference to the next LinkedListNode in the Linked List.
	 * 
	 * @param	next	The reference to the next LinkedListNode in the Linked List.
	 */
	public void setNext(Node<E> next) {
		this.next = next;
	}
}
