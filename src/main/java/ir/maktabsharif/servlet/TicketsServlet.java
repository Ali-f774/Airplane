package ir.maktabsharif.servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ir.maktabsharif.dto.TicketReqDto;
import ir.maktabsharif.model.Ticket;
import ir.maktabsharif.service.TicketService;
import ir.maktabsharif.util.LocalDateTimeTypeAdapter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet("/tickets")
public class TicketsServlet extends HttpServlet {
    private final TicketService service = new TicketService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String departure = req.getParameter("departure");
        String destination = req.getParameter("destination");
        if (departure == null || departure.isEmpty() || destination == null || destination.isEmpty() ) {
            resp.sendRedirect(req.getContextPath() + "/htmls/pre_buy.jsp");
            return;
        }
        List<Ticket> availableRouteTickets = service.getAvailableRouteTickets(departure, destination);
        req.setAttribute("tickets",availableRouteTickets);
        req.setAttribute("departure",departure);
        req.setAttribute("destination",destination);
        req.getRequestDispatcher("/htmls/tickets.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        Gson gson = new Gson();
        BufferedReader reader = req.getReader();
        TicketReqDto dto = gson.fromJson(reader, TicketReqDto.class);
        System.out.println(dto);
        List<Ticket> sortedRouteTickets = service.getSortedRouteTickets(dto.getDeparture(), dto.getDestination(), dto.getColumnName(), dto.isAsc());
        Gson customGson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class,new LocalDateTimeTypeAdapter())
                .create();
        String json = customGson.toJson(sortedRouteTickets);
        resp.getWriter().write(json);

    }
}
