package entity;

public class ItemEntity {
    private long id;
    private String name;
    private String description;

    public ItemEntity(long id, String name, String description){
        this.id = id;
        this.name = name;
        this.description = description;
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
}
