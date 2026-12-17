package com.example.athleticcenter.athleticcenter;

import com.example.athleticcenter.athleticcenter.domain.SportCenter;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
       SportCenter sportCenter = new SportCenter("Athletic Center","Thessaloniki");
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/athleticcenter/athleticcenter/admin-view.fxml")
        );
        Scene scene = new Scene(loader.load());
        MainController controller = loader.getController();
        controller.setSportCenter(sportCenter);
        stage.setTitle("Athletic Center");
        stage.setScene(scene);
        stage.show();
    }
}
