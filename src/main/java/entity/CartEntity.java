package entity;

import java.util.ArrayList;

public class CartEntity {
    private ArrayList<ItemEntity> items;

    public CartEntity(){
        this.items = new ArrayList<>();
    }
    public void add(ItemEntity item){
        this.items.add(item);
    }

    public ArrayList<ItemEntity> getItems() {
        return items;
    }
}
