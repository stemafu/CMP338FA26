
public class Student  {
	
	private String firstName;
	private String lastName;
	private int age;
	private int key;
	
	
	public Student(String firstName, String lastName, int age, int key){
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.key = key;
	}

	
	public int getKey() {
		return key;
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

	

	
}
