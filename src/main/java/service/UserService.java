package service;

import dao.UserDao;
import util.HashUtil;
import entity.UserEntity;

public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao){
        this.userDao = userDao;
    }
    public UserEntity authenticateUser(String email, String password) {
        UserEntity user = userDao.get(email);
        if (user == null){
            System.out.println("no user with such email");
            return null;
        }
        if (HashUtil.verifyPassword(password, user.getHashPassword())){
            return user;
        }
        System.out.println("wrong password");
        return null;
    }
    public boolean registrateUser(String email, String password){
        return userDao.create(email, HashUtil.hashPassword(password));
    }
    public boolean isEmailTaken(String email){
        UserEntity user = userDao.get(email);
        return user != null;
    }
    public long getUserId(String email){
        UserEntity user = userDao.get(email);
        return user.getId();
    }
}
