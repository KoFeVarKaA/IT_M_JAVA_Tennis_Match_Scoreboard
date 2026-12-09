package tennisMatchScoreboard.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebServlet(urlPatterns = "/match-new", description = "Создание новых матчей")
public class MatchNewServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchNewServlet.class);

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
            
    }
}
