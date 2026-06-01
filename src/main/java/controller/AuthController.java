package controller;
import dto.LoginDto;
import dto.UserDto;
import enums.UserRole;
import sevise.AuthServise;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.time.LocalTime;
import java.util.Optional;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

import static utils.Util.*;

public class AuthController {

    private final AuthServise authServise=AuthServise.getInstance();
    private  final UserController userController= new UserController();


    public  void  AuthMenu(){
        while (true){
            System.out.println("""
                    1. Login
                    2. Registration
                    0. Exit""");
            int menu = getNum("Choose one");
            switch (menu){
                case 1->login();
                case 2->registration();
                case 0->{return;}
            }
        }
    }
    private void registration(){

        String fullName = getstr("Enter full name");
        String email = getstr("Enter email");//alibek@gmail.com
        String password = getstr("Enter password");


        int randomNumber = new Random().nextInt(10000,100000);
        sendMessage(email,randomNumber);

        LocalTime localTime=LocalTime.now().plusMinutes(1);

       int number=getNum("Enter code");

       if (LocalTime.now().isBefore(localTime)&& number==randomNumber){
           System.out.println("OK");
           UserDto dto=new UserDto("",fullName,email,password);
           boolean res= authServise.registration(dto);
           if (res){
               System.out.println("Succesfully");
           }else {
               System.out.println(" Registration error");
           }
       }else {
           System.out.println("Error");
       }
    }
    private void login(){
        String email = getstr("Enter email");//alibek@gmail.com
        String password = getstr("Enter password");
        LoginDto dto=new LoginDto(email,password);

        Optional<UserRole> optional=authServise.login(dto);
        if (optional.isEmpty()){
            System.out.println("Wrong");
            return;
        }

        UserRole role=optional.get();


        switch (role){
           case USER -> userController.menu();
           //case ADMIN -> AdminMenu();
        }


    }
    private  void sendMessage(String email, int num) {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "sandbox.smtp.mailtrap.io");
        properties.put("mail.smtp.port", "2525");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.auth", "true");

        String userName = "f8c688858f2883";
        String password = "a19bae63f94fda";

        Session session = getSession(properties, userName, password);

        Message message = new MimeMessage(session);

        try {
            message.setSubject("This is subject");
            message.setContent("<h1 style=\"color:red;\"> Body of mail here: " + num + " </h1>", "text/html");

            message.setFrom(new InternetAddress());
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));
        } catch (MessagingException e) {
            e.printStackTrace();
        }

        CompletableFuture.runAsync(() -> {
            try {
                Transport.send(message);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        });
        System.out.println("Message sent succesfully");
    }
    private static Session getSession(Properties properties,String username,String password){
        return Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return super.getPasswordAuthentication();
            }
        });
    }

}

