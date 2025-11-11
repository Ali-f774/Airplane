package ir.maktabsharif.repository;

import ir.maktabsharif.model.Ticket;
import ir.maktabsharif.util.EntityFactory;

import java.util.List;

public class TicketRepository extends Repository<Ticket> {
    public TicketRepository() {
        super(Ticket.class, EntityFactory.get());
    }

    public List<Ticket> getAvailableRouteTickets(String departure, String destination) {
        String jpql = "select t from Ticket t where t.departure = :dep AND t.destination = :des";
        return this.em.createQuery(jpql, Ticket.class).setParameter("dep", departure).setParameter("des", destination)
                .getResultList();
    }
    public boolean ticketExist(Ticket ticket){
        Long count =  em.createQuery("select count(t) from Ticket t where t.departure = :dep AND t.destination = :des AND departureTime = :depT", Long.class)
                .setParameter("dep",ticket.getDeparture())
                .setParameter("des",ticket.getDestination())
                .setParameter("depT",ticket.getDepartureTime())
                .getSingleResult();

        return count > 0;
    }
    public List<Ticket> getSortedRouteTickets(String departure,String destination,String columnName,boolean asc){
        try {

            String jpql = "select t from Ticket t where t.departure = :dep and t.destination = :des order by "
                    + "t." + columnName + ((asc) ? " asc" : " desc");
            List<Ticket> resultList = em.createQuery(jpql, Ticket.class)
                    .setParameter("dep", departure)
                    .setParameter("des", destination)
                    .getResultList();
            return resultList;
        }catch (Exception e){
            System.out.println(e);
            return null;
        }

    }
}
