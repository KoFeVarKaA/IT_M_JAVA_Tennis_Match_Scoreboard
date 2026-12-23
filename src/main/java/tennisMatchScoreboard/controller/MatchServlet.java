package tennisMatchScoreboard.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dto.request.MatchPostRequestDto;
import tennisMatchScoreboard.service.MatchService;
import tennisMatchScoreboard.service.validator.PathValidator;
import tennisMatchScoreboard.service.validator.PlayerValidator;
import tennisMatchScoreboard.service.validator.UuidValidator;

import java.util.UUID;

@WebServlet(urlPatterns = "/matches/*",
        description = "Начисление очка игроку, получение текущего счёта матча по его uuid")
public class MatchServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchServlet.class);
    private MatchService service;
    private PathValidator pathValidator;
    private UuidValidator uuidValidator;
    private PlayerValidator playerValidator;

    @Override
    public void init() {
        ServletContext context = getServletContext();
        this.service = (MatchService) context.getAttribute("matchService");
        this.pathValidator = (PathValidator) context.getAttribute("pathValidator");
        this.uuidValidator = (UuidValidator) context.getAttribute("uuidValidator");
        this.playerValidator = (PlayerValidator) context.getAttribute("playerValidator");
    }

    //    Реализовать doGet и doPost (смотри в нейронке)
    //    doPost - начисление очка указанному игроку и получение обновлённого счёта
    //    doGet - получение текущего счёта матча по его uuid

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        String messageRequest = "doGET - /matches";
        String pathInfo = request.getPathInfo();
        pathValidator.validate(messageRequest, pathInfo, 3);
        String uuidRaw =  pathInfo.split("/")[1];
        uuidValidator.validate(messageRequest, uuidRaw);
        UUID uuid = UUID.fromString(uuidRaw);

        MatchPostRequestDto requestDto = new MatchPostRequestDto(
                uuid,
                request.getParameter("name"));
        LOGGER.info("{} data = {}", messageRequest, requestDto);
        playerValidator.validate(messageRequest, requestDto.name());

        service.addPoint(requestDto);

        response.setStatus(HttpServletResponse.SC_OK);
    }
}
