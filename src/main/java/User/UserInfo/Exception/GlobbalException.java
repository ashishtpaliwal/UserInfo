package User.UserInfo.Exception;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobbalException {
@ExceptionHandler(UserNotFound.class)

 	public ResponseEntity<String> handleUserNotFound(UserNotFound ex) {
     return ResponseEntity
             .status(HttpStatus.NOT_FOUND)
             .body(ex.getMessage());
    }
}