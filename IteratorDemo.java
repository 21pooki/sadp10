/*
Q11. Implement Iterator Pattern for menu items.

👉 Description:
   The Iterator pattern provides a way to access elements of a collection sequentially without exposing its structure.
*/

import java.util.*;

class MenuItem {
    private final String name;
    public MenuItem(String name) { this.name = name; }
    public String getName() { return name; }
}

interface MenuIterator {
    boolean hasNext();
    MenuItem next();
}

class Menu {
    private final List<MenuItem> items = new ArrayList<>();
    public void addItem(String name) { items.add(new MenuItem(name)); }
    public MenuIterator iterator() {
        return new MenuIterator() {
            private int index = 0;
            public boolean hasNext() { return index < items.size(); }
            public MenuItem next() { return items.get(index++); }
        };
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.addItem("Breakfast");
        menu.addItem("Lunch");
        menu.addItem("Dinner");

        MenuIterator it = menu.iterator();
        while (it.hasNext()) {
            System.out.println("Menu: " + it.next().getName());
        }
    }
}
