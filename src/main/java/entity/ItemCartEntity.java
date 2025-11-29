package entity;

public class ItemCartEntity {
    private ItemEntity item;
    private int count;

    public ItemCartEntity(ItemEntity item, int count){
        this.item = item;
        this.count = count;
    }

    public ItemEntity getItem() {
        return item;
    }

    public int getCount() {
        return count;
    }
}
