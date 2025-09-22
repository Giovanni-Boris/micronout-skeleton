package example.micronaut.exception;


import io.micronaut.context.annotation.Replaces;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import io.micronaut.web.router.exceptions.UnsatisfiedBodyRouteException;
import jakarta.inject.Singleton;

import java.util.NoSuchElementException;

@Singleton
@Produces(MediaType.APPLICATION_JSON)
@Replaces(bean = ExceptionHandler.class)
public final class GlobalExceptionHandler implements ExceptionHandler<Exception, HttpResponse<ErrorResponse>> {

    @Override
    public HttpResponse<ErrorResponse> handle(HttpRequest request, Exception exception) {
        HttpStatus status;
        String errorMessage;

        if (exception instanceof NoSuchElementException) {
            status = HttpStatus.NOT_FOUND;
            errorMessage = "Resource not found";
        } else if (exception instanceof IllegalArgumentException || exception instanceof UnsatisfiedBodyRouteException) {
            status = HttpStatus.BAD_REQUEST;
            errorMessage = "Bad request";
        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            errorMessage = "Internal server error";
            exception.printStackTrace(); // log unexpected exceptions
        }

        ErrorResponse body = new ErrorResponse(
                status.getCode(),
                errorMessage,
                exception.getMessage(),
                request.getPath()
        );

        return HttpResponse.status(status)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body);
    }
}