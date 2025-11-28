package service;

import dao.ItemDao;

public class ItemService {
    private final ItemDao itemDao;

    public ItemService(ItemDao itemDao){
        this.itemDao = itemDao;
    }
}
