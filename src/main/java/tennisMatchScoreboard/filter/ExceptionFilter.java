package tennisMatchScoreboard.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tennisMatchScoreboard.dto.response.ErrorResponseDto;
import tennisMatchScoreboard.exceptions.BaseException;
import tennisMatchScoreboard.utils.ResponseMakerUtil;

@WebFilter("/*")
public class ExceptionFilter extends HttpFilter {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExceptionFilter.class);

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response,
                         FilterChain chain) {
        try {
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, PATCH, DELETE, OPTIONS");
            response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
            chain.doFilter(request, response);
        } catch (BaseException e) {
            ResponseMakerUtil.sendJson(
                    response, e.getErrorCode(), new ErrorResponseDto(e.getMessage()));

        } catch (Exception e) {
            LOGGER.error("Неопределенная ошибка (500 Internal Server Error): ", e);
            ResponseMakerUtil.sendJson(
                    response,
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    new ErrorResponseDto("Внутренняя ошибка сервера. Попробуйте позже")
            );

        }
    }
}
