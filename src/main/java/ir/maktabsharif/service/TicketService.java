package ir.maktabsharif.service;

import ir.maktabsharif.model.Ticket;
import ir.maktabsharif.repository.TicketRepository;

import java.util.List;

public class TicketService extends Service<Ticket> {
    private final TicketRepository ticketRepository;
    public TicketService() {
        super(new TicketRepository());
        ticketRepository = (TicketRepository) this.repository;
    }

    public List<Ticket> getAvailableRouteTickets(String departure, String destination) {
        return this.ticketRepository.getAvailableRouteTickets(departure,destination);
    }
    public boolean ticketExist(Ticket ticket){
        return ticketRepository.ticketExist(ticket);
    }
    public synchronized void buyTicket(Ticket ticket,int quantity) {
        if (ticket == null || quantity < 1)
            throw new IllegalArgumentException("Invalid Inputs");
        if (ticket.getQuantity() < quantity)
            throw new IllegalArgumentException("Stock is Full!");
        ticket.setQuantity(ticket.getQuantity() - quantity);
        addOrUpdate(ticket);
    }
    public List<Ticket> getSortedRouteTickets(String departure,String destination,String columnName,boolean asc) {
        return ticketRepository.getSortedRouteTickets(departure,destination,columnName,asc);
    }
}
