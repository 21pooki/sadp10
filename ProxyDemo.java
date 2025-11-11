/*
Q10. Implement Proxy Pattern to manage image loading efficiently.

👉 Description:
   The Proxy pattern controls access to a heavy or expensive object (like an image).
   Here, the proxy loads the real image lazily.
*/

interface Image {
    void display();
}

class RealImage implements Image {
    private final String filename;
    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }
    private void loadFromDisk() { System.out.println("Loading image: " + filename); }
    public void display() { System.out.println("Displaying image: " + filename); }
}

class ProxyImage implements Image {
    private final String filename;
    private RealImage realImage;

    public ProxyImage(String filename) { this.filename = filename; }

    public void display() {
        if (realImage == null)
            realImage = new RealImage(filename);
        realImage.display();
    }
}

public class ProxyDemo {
    public static void main(String[] args) {
        Image img = new ProxyImage("photo.jpg");
        img.display();  // Loads & displays
        img.display();  // Uses cached RealImage
    }
}
