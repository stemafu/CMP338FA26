
public class hashTableDriver {

	public static void main(String[] args) {


		HashTable<Person<Integer>, Integer> hashTable;
		
		hashTable = new HashTable<Person<Integer>, Integer>();
		
		Person p1 = new Person("John", "Smith", 21, 40);
		
		hashTable.insert(p1);
		
	

	}

}
