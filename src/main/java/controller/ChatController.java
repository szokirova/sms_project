package controller;


import dto.MessageDto;
import dto.UserDto;
import sevise.ChatServise;
import static utils.Util.*;
import java.util.List;

public class ChatController {

    private final ChatServise chatServise=ChatServise.getInstance();
    private static ChatController chatController;
    private ChatController(){}

    public static ChatController getInstance(){
        if (chatController==null){
           chatController=new ChatController();
        }
        return chatController;
    }

    public void chat(UserDto dto) {

        System.out.println("----"+dto.fullName()+"----");
        List<MessageDto> list=chatServise.getchat(currentUserId,dto.id());
        for (MessageDto message: list) {
            //TODO date
            if (message.fromId().equals(currentUserId)){
                System.out.println("\t\t\t"+message.sms()+"  "+message.time());
            }else {
                System.out.println(message.sms()+"  "+message.time());
            }
        }
        System.out.println("""
                1.Write
                2.Delete
                3.Edit
                0.Back""");
        int menu=getNum("Choose one");
        switch (menu){
            case 1 -> write(dto.id());
            //case 2
            //case 3
            //case 0
        }

    }

    private  void  write(String toUserId){
        String text=getstr("write");
        MessageDto dto=new MessageDto("",currentUserId,toUserId,text,null,null);
        chatServise.createMessage(dto);

    }
    public void showUserChats() {

    }
}
