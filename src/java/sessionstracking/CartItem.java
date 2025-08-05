// CartItem.java
package sessionstracking;

import java.io.Serializable;

public class CartItem implements Serializable {
    private final String title;
    private final double price;

    public CartItem(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }
}

