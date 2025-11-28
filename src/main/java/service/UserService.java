package service;

import entity.UserEntity;

public interface UserService {
    UserEntity authenticateUser(String email, String password);
    boolean registrateUser(String email, String password);
    boolean isEmailTaken(String email);
}
