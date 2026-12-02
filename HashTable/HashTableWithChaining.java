import java.util.Iterator;

public class HashTableWithChaining <E extends KeyedElementInterface<K>, K> 
implements HashTableInterface<E, K>{
	
	
	private final static int NUMBEROFBUCKETS = 5;
	private LinkedList [] buckets;

	private int numElements;
	
	public HashTableWithChaining() {
		this.buckets = new LinkedList[NUMBEROFBUCKETS ];
		
		for(int i = 0; i < this.buckets.length; i++) {
			this.buckets[i] = new LinkedList();
		}
		
		numElements = 0;
	}

	@Override
	public Iterator<E> iterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return this.numElements;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return this.numElements == 0;
	}

	@Override
	public HashTableInterface<E, K> copy() throws InstantiationException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public E insert(E element) {
		
		K key = element.getKey();


		/*
		 * Given a key we can be able to compute a hashcode for that key using
		 * modulo arithmetic.
		 */

		// hashing

		int hashCodeIndex = key.hashCode() % this.buckets.length;
		
		
		
		/*
		 * Check to see if the key is already in the hashtable.
		 * 
		 * if it is already there we just update and return the element.
		 */
		
		
		if(! (this.buckets[hashCodeIndex].get(key) == null)) {
			
			E oldElement = (E)this.buckets[hashCodeIndex].get(key);
			
			this.buckets[hashCodeIndex].remove(key);
			
			buckets[hashCodeIndex].add(element);
			
			return oldElement ;
			
		}
		
		this.buckets[hashCodeIndex].add(element);
		this.numElements++;
		return null;
	}

	@Override
	public E get(K key) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public E remove(K key) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void removeAll() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getSizeOfLargestBucket() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double getAverageBucketSize() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Object[] getBuckets() {
		// TODO Auto-generated method stub
		return null;
	}

}
