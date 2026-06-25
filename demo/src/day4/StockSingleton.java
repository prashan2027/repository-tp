package day4;

public final class StockSingleton {
	
	private static Stock st;
	private StockSingleton() {
		
	}
	
	public static Stock getStock() {
		if(st==null) {
			st=new Stock();
		}
		return st;
	}

}
