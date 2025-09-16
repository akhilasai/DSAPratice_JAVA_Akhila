package JavaStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsMapExample {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User(1,"Akhila","Akhila@123","akhila@gmail.com"));
        users.add(new User(2,"Saroja","Saroja@123","Saroja@gmail.com"));
        users.add(new User(1,"Ravali","Ravali@123","Ravali@gmail.com"));

        List<UserDTO> userDTOS = new ArrayList<>();
        for(User user:users){
            userDTOS.add(new UserDTO(user.getId(),user.getUserName(),user.getEmail()));
        }

        for(UserDTO userDTO:userDTOS){
            System.out.println(userDTO);
        }

        //using Streams
        List<UserDTO> userDTOS1 = users.stream().map((new Function<User, UserDTO>() {
            @Override
            public UserDTO apply(User user) {
                return new UserDTO(user.getId(),user.getUserName(),user.getEmail());
            }
        })).collect(Collectors.toList());
        System.out.println(userDTOS1);

        users.stream().map((user) -> new UserDTO(user.getId(),user.getUserName(),user.getEmail()))
                .forEach((userDTO)->System.out.println(userDTO));
    }
}

class UserDTO{

    private int id;
    private String userName;

    private String email;

    public UserDTO(int id, String userName, String email) {
        super();
        this.id = id;
        this.userName = userName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }




    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
class User{
    private int id;
    private String userName;
    private String password;
    private String email;

    public User(int id, String userName, String password, String email) {
        super();
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}