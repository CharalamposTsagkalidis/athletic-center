package com.example.athleticcenter.athleticcenter;

import com.example.athleticcenter.athleticcenter.domain.SportCenter;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class MainController {

    private SportCenter sportCenter;

    public void setSportCenter(SportCenter sportCenter) {
        this.sportCenter = sportCenter;
    }

    @FXML
    private StackPane contentArea;

    @FXML
    public void initialize() {
        showDashboard();
    }

    @FXML
    public void showDashboard() {
        contentArea.getChildren().setAll(
                new Label("Welcome to Athletic Center Dashboard")
        );
    }

    @FXML
    public void showFacilities() {
//        contentArea.getChildren().setAll(
//                new Label("Manage Facilities")
//        );

        try{
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/athleticcenter/athleticcenter/facility-view.fxml")
            );
            Parent view = loader.load();
            FacilityController controller = loader.getController();
            controller.setSportCenter(sportCenter);
            contentArea.getChildren().setAll(view);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void showBookings() {
        contentArea.getChildren().setAll(
                new Label("Manage Bookings")
        );
    }

    @FXML
    public void showPricing() {
        contentArea.getChildren().setAll(
                new Label("Pricing Management")
        );
    }

    @FXML
    public void showReports() {
        contentArea.getChildren().setAll(
                new Label("Reports")
        );
    }
}
