package papers_please;

public class NID extends Person{

	String name, birthdate, sex, state, expire_date, id;
	
	
	public NID(String name, String birthdate, String sex, String state, String expire_date, String id) {
		
		this.name = name;
		this.birthdate = birthdate;
		this.sex = sex;
		this.state = state;
		this.expire_date = expire_date;
		this.id = id;
	}
}
