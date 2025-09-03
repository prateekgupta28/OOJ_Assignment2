class Book{
	int id;
	String title,author;
	boolean issued;
	static int totalIssuedBooks,idCounter;
	
	Book(String title,String author,boolean issued){
		this.id = ++idCounter;
		this.title = title;
		this.author = author;
		this.issued = issued;
		if(issued) totalIssuedBooks++;
	}
	void setTitle(String title){
		this.title = title;
	}
	
	String getTitle(){
		return title;
	}
	
	void setAuthor(String author){
		this.author = author;
	}
	
	String getAuthor(){
		return author;
	}
	
	void setIssued(boolean issued){
		this.issued = issued;
	}
	
	boolean getIssued(){
		return issued;
	}
	
	void showBook(){
		System.out.println("Book"+id+" issued? "+getIssued());
	}
	
	static void showTotalIssued(){
		System.out.println("Total books issued: "+totalIssuedBooks);
	}
}

class BookTracker{
	public static void main(String args[]){
		Book b1 = new Book( "Harry Potter","J.K. Rowling",true);
		Book b2 = new Book( "Five Point Someone","Chetan Bhagat",false);
		Book b3 = new Book( "Rich Dad Poor Dad", "Robert Kiyosaki",true);
		b1.showBook();
		b2.showBook();
		b3.showBook();
		Book.showTotalIssued();
	}
}