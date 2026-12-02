import java.util.Iterator;

/*
 * This used linear probing.
 */
public class HashTable<E extends KeyedElementInterface<K>, K> 
implements HashTableInterface<E, K>{

	private final static int NUMBEROFBUCKETS = 5;
	private Bucket [] buckets;

	private int numElements;

	public HashTable() {
		this.buckets = new Bucket[NUMBEROFBUCKETS];

		for(int i = 0; i < this.buckets.length; i++) {

			this.buckets[i] = new Bucket();
			this.buckets[i].isEmptyFromTheBeginning = true;
		}
		this.numElements = 0;

	}


	@Override
	public Iterator<E> iterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {

		return this.numElements;
	}

	@Override
	public boolean isEmpty() {

		return (this.numElements == 0);
	}

	@Override
	public HashTableInterface<E, K> copy() throws InstantiationException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public E insert(E element) {

		/*
		 * One of the attributed that an element will have is a key
		 * E extends KeyElementInterface. Because E extends KeyedElementInterface
		 * it is expected for E to have a key.
		 */



		K key = element.getKey();


		/*
		 * Given a key we can be able to compute a hashcode for that key using
		 * modulo arithmetic.
		 */

		// hashing




		int hashCodeIndex = key.hashCode() % this.buckets.length;

		//


		while(this.buckets[hashCodeIndex] != null) {

			/*
			 * If there is already a value at the computed index
			 * This is either a collision because they keys are different
			 * or they keys are the same, but we just need to update the element.
			 */


			E elementAtHashCodeIndex = (E)this.buckets[hashCodeIndex];

			if(elementAtHashCodeIndex.getKey().equals(element.getKey())) {

				/*
				 * If the key of the element to be inserted into the hashtable
				 * is the same as the key of the element that is at the index where we want 
				 * to insert the new element, then it means we just want to update the element.
				 *  
				 */
				this.buckets[hashCodeIndex].element = element;

				return elementAtHashCodeIndex;
			}


			///probe(int hashCodeIndex, int i)
			/// 
			hashCodeIndex = (hashCodeIndex + 1) % this.buckets.length;



		}


		this.buckets[hashCodeIndex].element = element;
		this.buckets[hashCodeIndex].isEmptyFromTheBeginning = false;
		this.numElements++;


		return null;
	}


	private int probe(int hashCodeIndex, int i) {

		// linear probing
		return (hashCodeIndex + 1) % this.buckets.length;
	}

	@Override
	public E get(K key) {

		if(this.isEmpty()) {
			return null;
		}else {

          // fix the loop 

			int hashCodeIndex = key.hashCode() % this.buckets.length;

			while(  !((E)this.buckets[hashCodeIndex].element).getKey().equals(key) && this.buckets[hashCodeIndex].isEmptyFromTheBeginning == false  ) {
				hashCodeIndex = (hashCodeIndex + 1) % this.buckets.length;
			}

			return (E)this.buckets[hashCodeIndex].element;

		}
	}

	@Override
	public E remove(K key) {
		
		if(this.isEmpty()) {
			return null;
		}
		
		
		
		int hashCodeIndex = key.hashCode() % this.buckets.length;
		// fix the loop 
		while(  !((E)this.buckets[hashCodeIndex].element).getKey().equals(key) ) {
			hashCodeIndex = (hashCodeIndex + 1) % this.buckets.length;
		}

		E removedElement = (E)this.buckets[hashCodeIndex].element;
		
		if (removedElement != null) {
			this.buckets[hashCodeIndex].element = null;
			this.numElements--;
		}
		
		return removedElement;
	}

	@Override
	public void removeAll() {
		this.buckets = new Bucket[NUMBEROFBUCKETS];

		for(int i = 0; i < this.buckets.length; i++) {

			this.buckets[i] = new Bucket();
			this.buckets[i].isEmptyFromTheBeginning = true;
		}
		this.numElements = 0;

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


class Bucket{
	public Object element;
	public boolean isEmptyFromTheBeginning;
}