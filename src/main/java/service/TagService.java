package service;

import dao.TagDao;
import entity.TagEntity;

import java.util.List;

public class TagService {
    TagDao tagDao;
    public TagService(TagDao dao){
        this.tagDao = dao;
    }
    public List<TagEntity> getItemTags(long itemId){
        return this.tagDao.getTags(itemId);
    }
    public List<TagEntity> getAll(){
        return this.tagDao.getTags();
    }
}
