package tennisMatchScoreboard.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dao.memory.OpenMatchInMemoryDao;
import tennisMatchScoreboard.dto.request.MatchesPostRequestDto;
import tennisMatchScoreboard.dto.response.MatchesPostResponseDto;
import tennisMatchScoreboard.service.MatchesService;
import tennisMatchScoreboard.service.validator.PlayerValidator;
import tennisMatchScoreboard.utils.ResponseMakerUtil;

import java.io.UnsupportedEncodingException;

@WebServlet(urlPatterns = "/matches", description = "Создание новых матчей")
public class MatchesServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchesServlet.class);
    private MatchesService service;

    public MatchesServlet () {}

    @Override
    public void init() {
        this.service = new MatchesService(new OpenMatchInMemoryDao());
    }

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
        PlayerValidator.validate(messageRequest, requestDto.firstPlayerName());
        PlayerValidator.validate(messageRequest, requestDto.secondPlayerName());
        MatchesPostResponseDto responseDto = service.postMatch(requestDto);
        LOGGER.info("{} - ответ: {}", messageRequest, responseDto.toString());
        ResponseMakerUtil.sendJson(response, HttpServletResponse.SC_CREATED, requestDto);
    }
}
