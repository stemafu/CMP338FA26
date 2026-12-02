import java.util.Iterator;
import java.util.Vector;

@SuppressWarnings("unchecked")

public class LinkedList<E extends KeyedElementInterface<K>, K> implements ListInterface<E, K> {
	
	private Node<E> head = null;
	private Node<E> tail = null;
	private int size;
	
	/*
	 * 
	 * Constructors
	 * 
	 */
	
	public LinkedList() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}
	
	/*
	 * 
	 * ListInterface Methods
	 * 
	 */

	@Override
	public int size() {
		return size;
	}
	
	@Override
	public boolean isEmpty() {
		if (head == null) {
			return true;
		}
		return false;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public ListInterface<E, K> copy() {
		ListInterface<E, K> copyList = new LinkedList<E, K>();
		Node<E> curNode = this.head;
		while (curNode != null) {
			copyList.add((E) curNode.getElement().copy());
			curNode = curNode.getNext();
		}
		return copyList;
	}

	@Override
	public Iterator<E> iterator() {
		/*ElementIterator<E> listIterator = null;
		Vector<E> elements = new Vector<E>(this.size);
		Node<E> curNode;

		if (!this.isEmpty()) {
			for ( curNode = head ; curNode != null ; curNode = curNode.getNext() ) {
				elements.add(curNode.getElement());
			}
		}
		listIterator = new ElementIterator<E>(elements);
	
		return listIterator;
		*/
		return null;
	}

	@Override
	public E add(E element) {
		// if an element with the same key exists, remove it from the list
		E oldElement = this.remove(element.getKey());

		Node<E> newNode = new Node<E>(element);
		
		// if the list is empty, the new Node becomes the head
		if (isEmpty()) {
			this.head = newNode;
		} else {
			this.tail.setNext(newNode);
		}
		this.tail = newNode;
		this.size++;
		
		return oldElement;
	}
	
	@Override
	public E get(K key) {
		Node<E> curNode = head;

		while ((curNode != null) && (!curNode.getElement().getKey().equals(key))) {
			curNode = curNode.getNext();
		}

		if (curNode == null) {
			return null;
		} else {
			return curNode.getElement();
		}
	}
	
	@Override
	public E replace(E element) {
		K key = element.getKey();
		Node<E> curNode = head;

		while ((curNode != null) && (!curNode.getElement().getKey().equals(key))) {
			curNode = curNode.getNext();
		}

		if (curNode == null) {
			return null;
		} else {
			E oldElement = curNode.getElement();
			curNode.setElement(element);
			return oldElement;
		}
	}
	
	@Override
	public E remove(K key) {
		Node<E> curNode = head;
		Node<E> prevNode = null;

		while ((curNode != null) && (!curNode.getElement().getKey().equals(key))) {
			prevNode = curNode;
			curNode = curNode.getNext();
		}
		
		if (curNode == null) {
			// not found
			return null;
		} else {
			if (curNode == this.head) {
				// removing the head
				this.head = this.head.getNext();
				this.size--;
				return curNode.getElement();
			} else if (curNode == this.tail) {
				// removing the tail
				prevNode.setNext(null);
				this.tail = prevNode;
				this.size--;
				return curNode.getElement();
			} else {
				prevNode.setNext(curNode.getNext());
				this.size--;
				return curNode.getElement();
			}
		} 
	}

	@Override
	public void removeAll() {
		head = null;
		tail = null;
		size = 0;
	}
	
	/*
	 * 
	 * utility methods
	 * 
	 */

	public void showList() {
		if (isEmpty()) {
			System.out.println("The Linked List Is Empty...");
		} else {
			System.out.print("The Linked List Contains: {");
			Node<E> curNode = this.head;
			while (curNode != null) {
				System.out.print(curNode.getElement() + ", ");
				curNode = curNode.getNext();
			}
			System.out.println("}");
		}
	}
}
