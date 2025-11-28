package entity;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//
//@Data
//@AllArgsConstructor
public class UserEntity {
    private long id;
    private String email;
    private String hashPassword;
    private boolean isAdmin;

    public UserEntity(long id, String email, String hashPassword, boolean isAdmin){
        this.id = id;
        this.email = email;
        this.hashPassword = hashPassword;
        this.isAdmin = isAdmin;
    }

    public long getId() {
        return id;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public String getEmail() {
        return email;
    }

    public String getHashPassword() {
        return hashPassword;
    }
}
