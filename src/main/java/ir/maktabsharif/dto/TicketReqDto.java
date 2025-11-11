package ir.maktabsharif.dto;

import lombok.Data;

@Data
public class TicketReqDto {
    private String departure;
    private String destination;
    private String columnName;
    private boolean asc;
}
