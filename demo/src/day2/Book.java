package day2;

public class Book {
	private String title;
	private Members meb;
	
	public Book(String title) {
		this.title=title;
	}
	
	
	
	public boolean status() {
		if(meb==null) {
			System.out.println(title+"  has not issued to any memeber");
			return false;
		}
		else {
			System.out.println(title+"  has issued to member  "+this.meb.getname());
			return true;
		}
		
	}
	
	public boolean isissued() {
		if(meb==null) {
			System.out.println(title+"  has not issued to any memeber");
			return false;
		}
		else {
			System.out.println(title+"  has issued to member  "+meb.getname());
			return true;
		}
		
	}
	
	public void assign(Members member) {
		if(this.meb!=null) {
			System.out.println(this.title+"  has  already issued to "+this.meb.getname());
		}else {
			this.meb=member;
			System.out.println(this.title+"  is succesfully issued to "+ this.meb.getname());
		}
		
	}



	public String gettitle() {
		// TODO Auto-generated method stub
		return this.title;
	}

}
