package papers_please;

public class EntryPermit extends Person{

	String name, birthdate, purpose, duration, expire_date, seal, id;
	
	
	public EntryPermit(String name, String birthdate, String purpose, String duration, String expire_date, String seal, String id) {
		
		this.name = name;
		this.birthdate = birthdate;
		this.purpose = purpose;
		this.duration = duration;
		this.expire_date = expire_date;
		this.seal = seal;
		this.id = id;
	}
}
