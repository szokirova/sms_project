package sevise;

import dto.MessageDto;
import entity.Message;
import entity.User;
import enums.Status;
import repository.ChatRepository;
import java.util.ArrayList;
import java.util.List;

public class ChatServise {
    private  final ChatRepository chatRepository=ChatRepository.getInstance();
    private final UserServise userServise=UserServise.getIntance();
    private static ChatServise chatServise;
    private ChatServise(){}

    public static ChatServise getInstance(){
        if (chatServise==null){
           chatServise=new ChatServise();
        }
        return chatServise;
    }



    public List<MessageDto> getchat(String currentUserId, String toId) {
        List<Message> massege = chatRepository.getMassege();
        List<MessageDto> res=new ArrayList<>();

        for (Message messages: massege) {
            if (messages.getFromUserId().equals(currentUserId) && messages.getToUserId().equals(toId)||
             messages.getFromUserId().equals(toId)&&messages.getToUserId().equals(currentUserId)){
                res.add( new MessageDto(messages.getId(),messages.getFromUserId(),messages.getToUserId(),messages.getSms(),messages.getLocalDate(),messages.getLocalTime()));
            }
        }


        return  res;
    }

    public void createMessage(MessageDto dto) {
       User user = userServise.getUserbyId((dto.fromId())).get();
       if (user.getStatus().equals(Status.BLOCK))return;
        Message message=new Message(dto.fromId(), dto.toId(), dto.sms());
        chatRepository.saveMessage(message);
    }
}
