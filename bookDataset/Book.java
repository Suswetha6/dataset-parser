package bookDataset;

public class Book {
  String name ; 
  String author ; 
  Float userRating ; 
  int reviews ;
  int price ; 
  int year ; 
  String genre ;

  public Book(String name, String author, Float userRating, int reviews, int price, int year, String genre) {
    this.name = name;
    this.author = author;
    this.userRating = userRating;
    this.reviews = reviews;
    this.price = price;
    this.year = year;
    this.genre = genre;
  }
}
