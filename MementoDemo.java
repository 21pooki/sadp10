/*
Q7. Implement the Memento Pattern for TextEditor undo functionality.

👉 Description:
   The Memento pattern captures and restores an object’s internal state without exposing its details.
*/

import java.util.*;

class TextEditor {
    private String text = "";

    public void type(String newText) { text += newText; }
    public String getText() { return text; }

    // Create a snapshot (Memento)
    public Memento save() { return new Memento(text); }

    // Restore last saved state
    public void restore(Memento m) { text = m.getSavedText(); }

    // Inner class - Memento
    public static class Memento {
        private final String savedText;
        private Memento(String text) { this.savedText = text; }
        private String getSavedText() { return savedText; }
    }
}

class History {
    private final Stack<TextEditor.Memento> states = new Stack<>();
    public void save(TextEditor.Memento m) { states.push(m); }
    public TextEditor.Memento undo() { return states.pop(); }
}

public class MementoDemo {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.type("Hello ");
        history.save(editor.save());
        editor.type("World!");
        System.out.println("Current Text: " + editor.getText());

        editor.restore(history.undo());
        System.out.println("After Undo: " + editor.getText());
    }
}
