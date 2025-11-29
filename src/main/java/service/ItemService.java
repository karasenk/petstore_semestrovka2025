package service;

import dao.ItemDao;
import entity.ItemEntity;

import java.util.List;

public class ItemService {
    private final ItemDao itemDao;

    public ItemService(ItemDao itemDao){
        this.itemDao = itemDao;
    }

    public List<ItemEntity> getList(int start, int count){
        return this.itemDao.getAll(start, count);
    }
    public int getCount(){
        return this.itemDao.count();
    }
    public int getCount(List<Long> tagIds){
        return this.itemDao.count(tagIds);
    }
    public ItemEntity getItem(long id){
        return this.itemDao.get(id);
    }
    public List<ItemEntity> getListWithTags(int start, int count, List<Long> tagIds){
        return itemDao.getListWithTags(start, count, tagIds);
    }
}