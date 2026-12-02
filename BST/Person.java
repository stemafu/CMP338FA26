
public class Person <K extends Comparable<? super K>> implements KeyedElementInterface<K> {
	
	private String firstName;
	private String lastName;
	private int age;
	private K key;
	
	
	public Person(String firstName, String lastName, int age, K key){
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.key = key;
	}

	@Override
	public K getKey() {
		return key;
	}

	@Override
	public KeyedElementInterface<K> copy() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	
	public int hashCode() {
		int result = 1;
		
		if(this.key == null) {
			
		}else {
			result = result + key.hashCode();
		}
		
		return result;
	}	
	
}
