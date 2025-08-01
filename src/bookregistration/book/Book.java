package bookregistration.book;

public class Book {
	private String bkIsbn;
	private String auther;
	private String title;
	private String yearpub;
	public Book(String bkIsbn, String auther, String title, String yearpub) {
		super();
		this.bkIsbn = bkIsbn;
		this.auther = auther;
		this.title = title;
		this.yearpub = yearpub;
	}
	public String getBkIsbn() {
		return bkIsbn;
	}
	public void setBkIsbn(String bkIsbn) {
		this.bkIsbn = bkIsbn;
	}
	public String getAuther() {
		return auther;
	}
	public void setAuther(String auther) {
		this.auther = auther;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getYearpub() {
		return yearpub;
	}
	public void setYearpub(String yearpub) {
		this.yearpub = yearpub;
	}
	@Override
	public String toString() {
		return "Book [bkIsbn=" + bkIsbn + ", auther=" + auther + ", title=" + title + ", yearpub=" + yearpub + "]";
	}
	
	

}
