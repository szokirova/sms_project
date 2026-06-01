package repository;

import entity.Message;


import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class ChatRepository {
    private static ChatRepository chatRepository;
    private ChatRepository(){}

    public static ChatRepository getInstance(){
        if (chatRepository==null){
            chatRepository=new ChatRepository();
        }
        return chatRepository;
    }
    public void saveMessage(Message message){
        List<Message> messages=getMassege();
        messages.add(message);
        saveMessages(messages);
    }
    private void saveMessages(List<Message> list){
        try {
            FileOutputStream fileOutputStream=new FileOutputStream("src/main/java/repository/chat.txt");
            ObjectOutputStream objectOutputStream=new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }





    public List<Message> getAllMessage(){
        return  getMassege();
    }

    public List<Message> getMassege(){
        try {
            FileInputStream fileInputStream=new FileInputStream("src/main/java/repository/chat.txt");
            ObjectInputStream objectInputStream=new ObjectInputStream(fileInputStream);
            List<Message> list=(List<Message>) objectInputStream.readObject();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        return Collections.emptyList();
    }

    {
        List<Message> currentList=getMassege();
        if (currentList.isEmpty()){
            List<Message> list=new ArrayList<>();
            list.add(new Message("ali@gmail.com","vali@gmail.com","Hello"));
            saveMessages(list);
        }
    }

}
