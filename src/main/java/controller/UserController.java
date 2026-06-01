package controller;


import dto.UserDto;
import sevise.UserServise;

import java.util.ArrayList;
import java.util.List;

import static utils.Util.*;
public class UserController {



    private final ChatController Chatcontroller=ChatController.getInstance();
    private final UserServise userServise=UserServise.getIntance();
    public void  menu(){
        while (true){
            System.out.println("""
                    1.My chats
                    2.Users
                    3.Search
                    0.Log Out""");
            int menu=getNum("Choose one");
            switch (menu){
                case 1->{Chatcontroller.showUserChats();}
                case 2->{showAllUsers();}
                case 3->{searchUser();}
                case 0->{return;}
            }
        }
    }

    private void showAllUsers() {
        List<UserDto> list=userServise.getAllUsers();
        for (int i = 0; i <list.size() ; i++) {
            System.out.println(i+": "+list.get(i).fullName());
        }

        int index = getNum("Choose one by index");
        UserDto dto = list.get(index);


        Chatcontroller.chat(dto);


    }

    private void searchUser() {
        String fullnameOrEmail=getstr("Enter full name ore email");
        List<UserDto> userlist=userServise.searchUser(fullnameOrEmail);
        for (int i = 0; i <userlist.size() ; i++) {
            System.out.println(i+": "+userlist.get(i).fullName()+"  "+userlist.get(i).email());
        }

        int index = getNum("Choose one by index");
        UserDto dto = userlist.get(index);
        Chatcontroller.chat(dto);
    }

}
