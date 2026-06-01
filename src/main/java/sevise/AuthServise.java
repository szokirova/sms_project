package sevise;

import dto.LoginDto;
import dto.UserDto;
import entity.User;
import enums.Status;
import enums.UserRole;
import repository.UserRepository;
import utils.Util;

import java.rmi.server.UID;
import java.util.Optional;
import java.util.UUID;

public class AuthServise {

    private static AuthServise authServise;
    private AuthServise(){}

    public static AuthServise getInstance(){
        if (authServise==null){
            authServise=new AuthServise();
        }
        return authServise;
    }

    final UserRepository userRepositiry =UserRepository.getInstance();

    public Boolean registration(UserDto dto) {
        Optional<User> userByEmail = userRepositiry.getUserByEmail(dto.email());

        if (userByEmail.isPresent())return false;

        User user=new User(UUID.randomUUID().toString(), dto.fullName(), dto.email(), dto.password(), Status.ACTIVE, UserRole.USER);
        userRepositiry.saveUser(user);
        return true;
    }

    public Optional<UserRole> login(LoginDto dto) {
        Optional<User> userByEmail = userRepositiry.getUserByEmail(dto.email());
        if (userByEmail.isEmpty())return Optional.empty();

        User user=userByEmail.get();
        if (!user.getPassword().equals(dto.password()))return Optional.empty();

        Util.currentUserId=user.getId();

        return Optional.of(user.getRole());
    }
}
