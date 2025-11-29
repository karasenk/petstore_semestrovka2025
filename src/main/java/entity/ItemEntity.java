package entity;

public class ItemEntity {
    private long id;
    private String name;
    private String description;
    private int price;

    public ItemEntity(long id, String name, String description, int price){
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
