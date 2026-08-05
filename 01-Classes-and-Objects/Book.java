/**
 * Represents a book that tracks reading progress.
 * A Book has a title, an author, a total number of pages,
 * and the reader's current page.
 * Date: 12 September 2025
 *
 * @author Nasim Bidel
 * @version 1.0
 */

 public class Book{
    /** The title of the book */
    private String title;

    /** the author of the book */
    private String author;

    /** The totla number of pages in th book */
    private int pages;

    /** The page the reader is currently on */
    private int currentPage;

    /**
    * Constructs a Book with the specified title, author, and number of pages.
     * The reader starts on page 1.
     * @param title the title of the book
     * @param author the author of the book
     * @param pages the total number of pages
     */
    public Book(String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.currentPage = 1;
    }

   /**
     * Advances the reader by the specified number of pages.
     * The current page cannot exceed the total number of pages.
     *
     * @param amount the number of pages to read
     */
    public void read(int amount){
        this.currentPage = (this.currentPage + amount > this.pages)
        ? this.pages
        : this.currentPage + amount;    }

     /**
     * Calculates the percentage of the book that has been read.
     *
     * @return the reading progress as a percentage
     */
    public double progress(){
        return (double) currentPage / pages * 100;
    }

    /**
     * Returns the current page.
     * 
     * @return the current page number
     */
    public int getCurrentPage(){
        return currentPage;
    }        

    /**
     * Returns a string representation of the page
     * 
     * @return the book's title, author, and total number of pages
     */
    @Override
    public String toString(){
        return "'" + title + "' by " + author + "( " + pages +" pages )";
    }
}

/**
 * Demonstrates the use of the Book class.
 *
 * @author Nasim Bidel
 * @version 1.0
 */
  class TestBook{
    /**
     * The entry point of the program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Book book = new Book("Dune", "Frank Herbert", 412);
        System.out.println(book);
        book.read(50);
        book.read(30);
        System.out.printf("On page %d - %.1f%% done%n",
                book.getCurrentPage(), book.progress());
    }
}