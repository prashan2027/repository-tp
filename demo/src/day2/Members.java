package day2;

public class Members {

	private String name;
	private Book bk;
	
	public Members(String name) {
		this.name=name;
	}
	
	
	public void status() {
		if(bk==null) System.err.println(name+"  has not issued book ");
		else System.err.println(name+"  issued book of "+this.bk.gettitle());
	}
	
	public boolean isissued() {
		if(bk==null) {
			System.out.println(this.name+"  has not issued to any book");
			return false;
		}
		else {
			System.out.println(this.name+"  has issued a book of "+this.bk.gettitle());
			return true;
		}
		
	}
	
	public void assign(Book bk) {
		if(this.bk!=null) 
		{ 
			System.out.println(this.name+"  has already assigned a book :"+this.bk.gettitle());
		}else {
			this.bk=bk;
			System.out.println(this.name+" succesfully assigned book of :"+this.bk.gettitle());
		}
	}


	public String getname() {
		// TODO Auto-generated method stub
		return this.name;
	}
	
}
