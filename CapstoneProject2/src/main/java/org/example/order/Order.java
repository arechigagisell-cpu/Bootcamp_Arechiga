package org.example.order;

import org.example.menu.MenuItem;
import org.example.menu.Drink;
import org.example.menu.Sandwich;
import java.util.ArrayList;

public class Order {
    private ArrayList<org.example.menu.MenuItem> items = new ArrayList<>();

    public void addItem(org.example.menu.MenuItem item){
        items.add(item);
    }
    public int getItemCount(){
        return items.size();
    }
    public MenuItem getItem(int index){
        return items.get(index);
    }
    public double getComboDiscount(){
        int sandwichesAvailable = 0;
        for (MenuItem item : items){
            if (item instanceof Sandwich){
                sandwichesAvailable++;
            }
        }
        double includedDrinkTotal = 0;
        for (MenuItem item : items){
            if (item instanceof Drink && sandwichesAvailable > 0){
                includedDrinkTotal += item.getPrice();
                sandwichesAvailable--;
            }
        }
        return includedDrinkTotal;
    }
    public double getTotal(){
        return getSubtotal() - getComboDiscount();
    }
    public boolean isEmpty(){
        return items.isEmpty();
    }
    public double getSubtotal(){
        double total = 0;

        for (MenuItem item : items){
            total += item.getPrice();
        }
        return total;
    }
    public String getOrderDetails() {
        String divider = "─".repeat(50);
        String shopName = "The Little Matcha Club";
        String details = " ".repeat((50 - shopName.length()) / 2)
                + shopName + "\n\n";

        if (items.isEmpty()) {
            details += "  Your order is empty.\n";
        }

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            String label = (i + 1) + ". " + item.getOrderName();

            details += String.format("  %-38s %9s%n",
                    label, String.format("$%.2f", item.getPrice()));

            String description = item.getOrderDescription();
            if (!description.isEmpty()) {
                details += "     " + description.replace("\n", "\n     ") + "\n";
            }
        }

        details += "\n";
        double discount = getComboDiscount();

        if (discount > 0) {
            details += String.format("  %-38s %9s%n",
                    "Subtotal", String.format("$%.2f", getSubtotal()));
            details += String.format("  %-38s %9s%n",
                    "Matcha combo discount", String.format("-$%.2f", discount));
        }

        details += String.format("  %-38s %9s%n",
                "Total", String.format("$%.2f", getTotal()));

        return details + divider + "\n";
    }
    public void displayOrder(){
        System.out.println(getOrderDetails());
    }
}
