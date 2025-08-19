package bookDataset;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;

class Reader { 

    public List<Book> books = new ArrayList<>();
    public void read(String filepath) throws Exception {
        System.out.println("Reading from file: " + filepath);
        System.out.println("Reading from file: " + filepath);
        // storing as a list of Book objects
       
        try (CSVReader reader = new CSVReader(new FileReader(filepath))) {
            String[] values;
            reader.readNext(); // skip header row

            while ((values = reader.readNext()) != null) {
                Book book = new Book(
                        values[0],  // title
                        values[1],  // author
                        Float.parseFloat(values[2]),  // userRating
                        Integer.parseInt(values[3]),  // reviews
                        Integer.parseInt(values[4]),  // price
                        Integer.parseInt(values[5]),  // year
                        values[6]   // genre
                );
                books.add(book);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // for (Book b : books) {
        //     System.out.println("Book Name: " + b.name);
        //     System.out.println("Author: " + b.author);
        //     System.out.println("User Rating: " + b.userRating);
        //     System.out.println("Reviews: " + b.reviews);
        //     System.out.println("Price: " + b.price);
        //     System.out.println("Year: " + b.year);
        //     System.out.println("Genre: " + b.genre);
        //     System.out.println("-----------------------------");
        // }
    }
}