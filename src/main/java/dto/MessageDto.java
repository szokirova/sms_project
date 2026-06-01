package dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record MessageDto(String Id, String fromId, String toId,String sms, LocalDate date,LocalTime time) {
}
