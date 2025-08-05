// SelectionsBean.java
// Manages a user's topic selections

package sessionstracking;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

@ManagedBean(name = "selectionsBean")
@SessionScoped
public class SelectionsBean implements Serializable {

    private static final HashMap<String, String> booksMap = new HashMap<>();
    private static final HashMap<String, Double> pricesMap = new HashMap<>();

    static {
        booksMap.put("java", "Java How to Program");
        booksMap.put("cpp", "C++ How to Program");
        booksMap.put("iphone", "iPhone for Programmers: An App-Driven Approach");
        booksMap.put("android", "Android for Programmers: An App-Driven Approach");

        // Prices for each book
        pricesMap.put("Java How to Program", 39.99);
        pricesMap.put("C++ How to Program", 37.99);
        pricesMap.put("iPhone for Programmers: An App-Driven Approach", 42.50);
        pricesMap.put("Android for Programmers: An App-Driven Approach", 41.25);
    }

    private Set<String> selections = new TreeSet<>();
    private String selection;

    public int getNumberOfSelections() {
        return selections.size();
    }

    public String getSelection() {
        return selection;
    }

    public void setSelection(String topic) {
        selection = booksMap.get(topic);
        if (selection != null) {
            selections.add(selection);
        }
    }

    // Returns Set instead of array for easier iteration with <ui:repeat>
    public Set<String> getSelections() {
        return selections;
    }

    // Gets the price for a single book (used in JSF <h:dataTable>)
    public double getBookPrice() {
        return 39.99; // Default price, used in older version
    }

    // Get price for a specific book title
    public double getPriceForBook(String title) {
        return pricesMap.getOrDefault(title, 0.0);
    }

    // Compute the total price
    public double getTotalPrice() {
        double total = 0.0;
        for (String book : selections) {
            total += getPriceForBook(book);
        }
        return total;
    }
}


/*************************************************************************
 * (C) Copyright 1992-2012 by Deitel & Associates, Inc. and              *
 * Pearson Education, Inc. All Rights Reserved.                          *
 *                                                                       *
 * DISCLAIMER: The authors and publisher of this book have used their    *
 * best efforts in preparing the book. These efforts include the         *
 * development, research, and testing of the theories and programs       *
 * to determine their effectiveness. The authors and publisher make      *
 * no warranty of any kind, expressed or implied, with regard to these   *
 * programs or to the documentation contained in these books. The authors*
 * and publisher shall not be liable in any event for incidental or      *
 * consequential damages in connection with, or arising out of, the      *
 * furnishing, performance, or use of these programs.                    *
 ************************************************************************/

