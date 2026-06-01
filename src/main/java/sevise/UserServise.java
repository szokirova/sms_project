package sevise;


import dto.UserDto;
import entity.User;
import repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserServise {

    private static UserServise userServise;

    private UserServise(){}
    public static UserServise getIntance(){
        if (userServise==null){
            userServise=new UserServise();
        }
        return userServise;
    }

    private final UserRepository userRepository=UserRepository.getInstance();
    public List<UserDto> getAllUsers() {
        List<User> list = userRepository.getList();
        List<UserDto> res=new ArrayList<>();
        for (User user : list) {
            UserDto dto=new UserDto(user.getId(),user.getFullname(),user.getEmail(), user.getPassword());
            res.add(dto);
        }
        return res;
    }

    public List<UserDto> searchUser(String fullnameOrEmail) {
        fullnameOrEmail=fullnameOrEmail.toLowerCase();
        List<UserDto> allUsers = getAllUsers();
        List<UserDto> res=new ArrayList<>();
        for (UserDto allUser : allUsers) {
            if (allUser.fullName().toLowerCase().contains(fullnameOrEmail)
                    || allUser.email().toLowerCase().contains(fullnameOrEmail)){
                res.add(allUser);

            };
        }
        return res;
    }
    public  Optional<User> getUserbyId(String id){
        return userRepository.getUserById(id);
    }
}

