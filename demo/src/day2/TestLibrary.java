package day2;

public class TestLibrary {
	public static void main(String[] args) {
		Book b=new Book("The monk who sold his ferrari");
		
		Members member=new Members("Robin Sharma");
		
		if(!b.isissued() && !member.isissued()) {
			b.assign(member);
			member.assign(b);
		}
		else {
			b.status();
			member.status();
		}
	}

}
