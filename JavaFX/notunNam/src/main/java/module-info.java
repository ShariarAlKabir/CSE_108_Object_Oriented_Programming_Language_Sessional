module com.example.notunnam {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens com.example.notunnam to javafx.fxml;
    exports com.example.notunnam;
}