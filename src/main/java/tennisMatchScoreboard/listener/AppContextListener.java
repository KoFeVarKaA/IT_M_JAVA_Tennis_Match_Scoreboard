package tennisMatchScoreboard.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import tennisMatchScoreboard.dao.jdbc.MatchJdbcDao;
import tennisMatchScoreboard.dao.jdbc.PlayerJdbcDao;
import tennisMatchScoreboard.dao.memory.OpenMatchInMemoryDao;
import tennisMatchScoreboard.service.MatchesService;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
//        MatchJdbcDao matchJdbcDao = new MatchJdbcDao();
//        PlayerJdbcDao playerJdbcDao = new PlayerJdbcDao();
        OpenMatchInMemoryDao openMatchDao = new OpenMatchInMemoryDao();

        MatchesService matchesService = new MatchesService(openMatchDao);

        ServletContext context = sce.getServletContext();
        context.setAttribute("matchesService", matchesService);
    }
}
