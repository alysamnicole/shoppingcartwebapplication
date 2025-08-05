/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessionstracking;

/**
 *
 * @author alysamiller
 */


import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("cart")
@SessionScoped
public class CartBean implements Serializable {
    private String selection;
    private List<CartItem> cart = new ArrayList<>();

    public String getSelection() {
        return selection;
    }

    public void setSelection(String selection) {
        this.selection = selection;
    }

    public List<CartItem> getCart() {
        return cart;
    }

    public String addToCart() {
        String title;
        double price;

        switch (selection) {
            case "java":
                title = "Java How to Program";
                price = 50.00;
                break;
            case "cpp":
                title = "C++ How to Program";
                price = 55.00;
                break;
            case "iphone":
                title = "iPhone for Programmers";
                price = 40.00;
                break;
            case "android":
                title = "Android for Programmers";
                price = 45.00;
                break;
            default:
                title = "Unknown";
                price = 0.00;
                break;
        }

        cart.add(new CartItem(title, price));
        return null; // stay on same page
    }

    public double getTotal() {
        double sum = 0;
        for (CartItem book : cart) {
            sum += book.getPrice();
        }
        return sum;
    }

    public int getNumberOfSelections() {
        return cart.size();
    }
}

