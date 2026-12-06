package design_practice.builder.user_management_system;
public class main {
    public static void main(String[] args) {
        
        User user1 = new UserBuilder("meenal", "meek@test.com")
        .age(27)
        .phone_number(123)
        .build();

        User user2 = new UserBuilder("Swasti", "swati@test.com")
        .age(20)
        .phone_number(567)
        .build();



        System.out.println(user1.toString());
        System.out.println(user2.toString());
    }

}
