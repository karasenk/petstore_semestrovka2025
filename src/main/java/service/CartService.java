package service;

import dao.CartDao;
import dao.ItemDao;
import entity.ItemCartEntity;
import entity.ItemEntity;

import java.util.ArrayList;
import java.util.List;

public class CartService {
    CartDao cartDao;

    public CartService(CartDao cartDao){
        this.cartDao = cartDao;
    }
    public void addItem(long userId, long itemId){
        int count = this.cartDao.getItemCount(userId, itemId);
        if (count == 0){
            this.cartDao.create(userId, itemId);
        }
        else {
            this.cartDao.updateItemCount(count + 1, userId, itemId);
        }
    }
    public void removeItem(long userId, long itemId){
        int count = this.cartDao.getItemCount(userId, itemId);
        if (count == 1){
            this.cartDao.delete(userId, itemId);
        }
        if (count > 1){
            this.cartDao.updateItemCount(count - 1, userId, itemId);
        }
    }
    public int getCount(long userId, long itemId){
        return this.cartDao.getItemCount(userId, itemId);
    }
    public List<ItemCartEntity> getCart(long userId){
        List<ItemCartEntity> cart = new ArrayList<>();
        ItemDao itemDao = new ItemDao();
        List<ItemEntity> items = itemDao.getCartItems(userId);
        for (ItemEntity item : items){
            int count = this.cartDao.getItemCount(userId, item.getId());
            cart.add(new ItemCartEntity(item, count));
        }
        return cart;
    }
    public void cleanCart(long userId){
        this.cartDao.delete(userId);
    }
}
