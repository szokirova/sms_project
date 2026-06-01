package entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public class Message implements Serializable {

    private  String id;

    private String fromUserId;
    private String toUserId;

    private String sms;

    private LocalDate localDate;
    private LocalTime localTime;


    public Message( String fromUserId, String toUserId, String sms) {
        this.id = UUID.randomUUID().toString();
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.sms = sms;
        this.localDate = LocalDate.now();
        this.localTime = LocalTime.now();
    }

    public String getId() {
        return id;
    }



    public String getFromUserId() {
        return fromUserId;
    }



    public String getToUserId() {
        return toUserId;
    }



    public String getSms() {
        return sms;
    }

    public void setSms(String sms) {
        this.sms = sms;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }


    public LocalTime getLocalTime() {
        return localTime;
    }

    @Override
    public String toString() {
        return  sms + "    " + localTime;
    }
}
