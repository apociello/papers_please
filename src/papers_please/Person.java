package papers_please;

public class Person extends Main{

	NID nid;
	EntryPermit entry_permit;
	
	
	public void createNID(String name, String birthdate, String sex, String state, String expire_date, String id) {
		
		this.nid = new NID(name, birthdate, sex, state, expire_date, id);
	}
	
	public void createEntryPermit(String name, String birthdate, String purpose, String duration, String expire_date, String seal, String id) {
		
		this.entry_permit = new EntryPermit(name, birthdate, purpose, duration, expire_date, seal, id);
	}
}
