package tennisMatchScoreboard.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import tennisMatchScoreboard.dao.jdbc.MatchJdbcDao;
import tennisMatchScoreboard.dao.jdbc.PlayerJdbcDao;
import tennisMatchScoreboard.dao.memory.OpenMatchInMemoryDao;
import tennisMatchScoreboard.service.MatchService;
import tennisMatchScoreboard.service.MatchesService;
import tennisMatchScoreboard.service.validator.PageValidator;
import tennisMatchScoreboard.service.validator.PathValidator;
import tennisMatchScoreboard.service.validator.PlayerValidator;
import tennisMatchScoreboard.service.validator.UuidValidator;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
//        MatchJdbcDao matchJdbcDao = new MatchJdbcDao();
//        PlayerJdbcDao playerJdbcDao = new PlayerJdbcDao();
        MatchJdbcDao matchDao = new MatchJdbcDao();
        OpenMatchInMemoryDao openMatchDao = new OpenMatchInMemoryDao();

        PathValidator pathValidator = new PathValidator();
        PageValidator pageValidator = new PageValidator();
        UuidValidator uuidValidator = new UuidValidator();
        PlayerValidator playerValidator = new PlayerValidator();

        MatchService matchService = new MatchService(openMatchDao);
        MatchesService matchesService = new MatchesService(openMatchDao, matchDao);

        ServletContext context = sce.getServletContext();
        context.setAttribute("pathValidator", pathValidator);
        context.setAttribute("pageValidator", pageValidator);
        context.setAttribute("uuidValidator", uuidValidator);
        context.setAttribute("playerValidator", playerValidator);

        context.setAttribute("matchService", matchService);
        context.setAttribute("matchesService", matchesService);
    }
}
