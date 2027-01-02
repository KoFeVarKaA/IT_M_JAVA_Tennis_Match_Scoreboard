package tennisMatchScoreboard.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dto.request.MatchesGetRequestDto;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesGetResponseDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;
import tennisMatchScoreboard.service.MatchesService;
import tennisMatchScoreboard.service.validator.PageValidator;
import tennisMatchScoreboard.service.validator.PlayerValidator;
import tennisMatchScoreboard.utils.ResponseMakerUtil;

import java.io.UnsupportedEncodingException;

@WebServlet(urlPatterns = "/matches",
        description = "Создание новых и получение списка завершенных матчей ")
public class MatchesServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchesServlet.class);
    private MatchesService service;
    private PlayerValidator playerValidator;
    private PageValidator pageValidator;

    public MatchesServlet () {}

    @Override
    public void init() {
        ServletContext context = getServletContext();
        this.service =
                (MatchesService) getServletContext().getAttribute("matchesService");
        this.pageValidator = (PageValidator) context.getAttribute("pageValidator");
        this.playerValidator = (PlayerValidator) context.getAttribute("playerValidator");
    }

    /// doGet - получение списка завершенных матчей
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        String messageRequest = "doGet - /matches";

        MatchesGetRequestDto requestDto = new MatchesGetRequestDto(
                request.getParameter("page"),
                request.getParameter("player_name")
        );
        LOGGER.info("{} data = {}", messageRequest, requestDto);
        pageValidator.validate(messageRequest, requestDto.page());
        playerValidator.validate(messageRequest, requestDto.playerName());

        MatchesGetResponseDto responseDto = service.getMatches(requestDto);
        ResponseMakerUtil.sendJson(response, HttpServletResponse.SC_OK, requestDto);
    }

    /// doPost - создание новых матчейй
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        String messageRequest = "doPost - /matches";

        MatchesPostRequestDto requestDto = new MatchesPostRequestDto(
                request.getParameter("firstPlayerName"),
                request.getParameter("secondPlayerName")
        );
        LOGGER.info("{} data = {}", messageRequest, requestDto);
        playerValidator.validateNames(
                messageRequest, requestDto.firstPlayerName(), requestDto.secondPlayerName());
        MatchesPostResponseDto responseDto = service.postMatch(requestDto);
        LOGGER.info("{} - ответ: {}", messageRequest, responseDto.toString());
        ResponseMakerUtil.sendJson(response, HttpServletResponse.SC_CREATED, requestDto);
    }
}

