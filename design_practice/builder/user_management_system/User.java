package design_practice.builder.user_management_system;

public class User {

    private final String uuid;
    private final String name;
    private final String email;
    private final int age;
    private final String address;
    private final String profile_picture;
    private final long number;

    User(String uuid, String name,String email, int age, String address, String url, long n){
        this.uuid = uuid;
        this.name =name;
        this.email= email;
        this.age= age;
        this.address = address;
        this.profile_picture = url;
        this.number = n;
    }

    @Override
    public String toString() {
        return "User{" +
                "uuid='" + uuid + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", profile_picture='" + profile_picture + '\'' +
                ", number=" + number +
                '}';
    }


}
