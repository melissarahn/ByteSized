module com.mycompany.bytesized {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.bytesized to javafx.fxml;
    exports com.mycompany.bytesized;
}
