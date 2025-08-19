package bookDataset;
class Driver  { 

   String filepath = "/home/suswetha/Downloads/bestsellers with categories.csv"; // Path to the CSV file - change as needed
   Reader r = new Reader();

   public Driver() throws Exception {
       r.read(filepath);
   }

   private void numberOfBooksbyAuthor(String author) throws Exception {
       int count = 0 ; 
       for (Book b : r.books) {
           if (b.author.equalsIgnoreCase(author)) {
               count++;
           }
       }
       System.out.println("Number of books by " + author + ": " + count); 
   }

    private void listofauthors() throws Exception {
        for (Book b : r.books) {
            System.out.println(b.author);
        }
    }

    private void namebooksbyauthor(String author) throws Exception {
        
        for (Book b : r.books) {
            if (b.author.equalsIgnoreCase(author)) {
                System.out.println(b.name);
            }
        }
    }

    private void classifywithuserrating(float rating) throws Exception {
        
        for (Book b : r.books) {
            if (b.userRating == rating) {
                System.out.println(b.name);
            }
        }
    }

    public void priceofbooksbyauthor(String author) throws Exception {
        
        for (Book b : r.books) {
            if (b.author.equalsIgnoreCase(author)) {
                System.out.println(b.name + " - $" + b.price);
            }
        }
    }


   public static void main(String[] args) throws Exception {
    //Main method 
    System.out.println("Welcome to the Book Dataset Application!");

    Driver driver = new Driver();
    System.out.println("List of authors in the dataset:");
    driver.listofauthors();
    // Author specific queries
    System.out.println("Name your favourite author:") ; 
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    String author = scanner.nextLine();
    driver.numberOfBooksbyAuthor(author);
    System.out.println("Number of books by " + author + ":");
    driver.namebooksbyauthor(author);
    System.out.println("Price of books by " + author + ":");
    driver.priceofbooksbyauthor(author);
    // User rating classification
    System.out.println("Enter a user rating to classify books:");
    float rating = scanner.nextFloat();
    driver.classifywithuserrating(rating);
    scanner.close();
  }


}