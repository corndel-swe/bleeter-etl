package models;

public class Hashtag {
    private final String name;
    private int count = 1;

    public Hashtag(String name) {
        this.name = name;
    }

    public void increment() {
        count += 1;
    }

    public int getCount() {
        return count;
    }

    public String getName() {
        return name;
    }
}
