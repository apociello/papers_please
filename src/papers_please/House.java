package papers_please;

public class House extends Main{

	Wife wife;
	Son son;
	Mother_In_Law mother_in_law;
	Uncle uncle;
	
	
	public House() {
		
		this.wife = new Wife("OK");
		this.son = new Son("OK");
		this.mother_in_law = new Mother_In_Law("OK");
		this.uncle = new Uncle("OK");
		
	}
}
