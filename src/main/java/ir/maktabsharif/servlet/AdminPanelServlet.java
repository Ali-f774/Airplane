package ir.maktabsharif.servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ir.maktabsharif.model.Ticket;
import ir.maktabsharif.repository.TicketRepository;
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

@WebServlet("/admin-panel")
public class AdminPanelServlet extends HttpServlet {

    private final TicketService service = new TicketService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/htmls/admin_panel.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            resp.setContentType("application/json");
            BufferedReader reader = req.getReader();

            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDateTime.class,new LocalDateTimeTypeAdapter())
                    .create();


            Ticket ticket = gson.fromJson(reader, Ticket.class);
            if (service.ticketExist(ticket)) {
                resp.setStatus(400);
                return;
            }
            service.addOrUpdate(ticket);
            resp.setStatus(200);
        } catch (Exception e) {
            resp.setStatus(404);
            System.out.println(e.getMessage());
        }
    }
}
