module com.example.marinetetris {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    //requires org.kordamp.bootstrapfx.core;
    //requires com.almasb.fxgl.all;

    opens com.example.marinetetris to javafx.fxml;
    exports com.example.marinetetris;
}
