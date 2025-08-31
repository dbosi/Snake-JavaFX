module com.example.snake {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;

    opens com.example.snake to javafx.fxml;
    exports com.example.snake;
    exports com.example.snake.Controllers;
    opens com.example.snake.Controllers to javafx.fxml;
}