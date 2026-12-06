package design_practice.builder.user_management_system;
import java.util.UUID;

public class UserBuilder {
    private String uuid;
    private String name;
    private String email;
    private int age;
    private String address;
    private String profile_picture;
    private long number;


    public UserBuilder(String name, String email){
        this.uuid = UUID.randomUUID().toString();
        this.name = name;
        this.email= email;

    }

    public UserBuilder name(String name){
        this.name = name;
        return this;
    }

    public UserBuilder age(int age){
        this.age = age;
        return this;
    }

    public UserBuilder address(String address){
        this.address = address;
        return this;
    }

    public UserBuilder profile_picture(String url){
        this.profile_picture = url;
        return this;
    }

    public UserBuilder phone_number(long n){
        this.number = n;
        return this;
    }

    public User build(){
        User user = new User(uuid,name,email, age, address, profile_picture, number);
        return user;
    }




}
