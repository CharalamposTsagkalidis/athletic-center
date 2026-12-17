package com.example.athleticcenter.athleticcenter;

import com.example.athleticcenter.athleticcenter.domain.SportCenter;
import com.example.athleticcenter.athleticcenter.domain.SportFacility;
import com.example.athleticcenter.athleticcenter.helper.CourtType;
import com.example.athleticcenter.athleticcenter.service.SportCenterService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class FacilityController {

    ObservableList<SportFacility> facilities =
            FXCollections.observableArrayList();

    private SportCenterService service = new SportCenterService();

    private SportCenter sportCenter;

        @FXML
        private Label totalFacilitiesLabel;

        @FXML
        private Label availableFacilitiesLabel;

        @FXML
        private TableView<SportFacility> facilityTable;

        @FXML
        private TableColumn<SportFacility, String> codeColumn;

        @FXML
        private TableColumn<SportFacility, String> typeColumn;

        @FXML
        private TableColumn<SportFacility, String> indoorColumn;

        public void setService(SportCenterService service){
            this.service = service;
            refreshTable();
        }

        public void setSportCenter(SportCenter sportCenter){
            this.sportCenter = sportCenter;
        }

    @FXML
    public void initialize() {

        codeColumn.setCellValueFactory(
                new PropertyValueFactory<>("courtCode")
        );

        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type")
        );

        indoorColumn.setCellValueFactory(
                new PropertyValueFactory<>("indoor")
        );

        facilityTable.setItems(facilities);
    }

    private void refreshTable() {
        facilities.setAll(service.getFacilities());
    }

    @FXML
    private void onAddFacility() {

        SportFacility facility =
                new SportFacility("T1", CourtType.TENNIS, true);

        service.addFacility(facility);

        refreshTable();
    }

    @FXML
    private void onRemoveFacility() {

        SportFacility selected =
                facilityTable.getSelectionModel().getSelectedItem();

        if (selected != null) {
            service.removeFacility(selected);
            refreshTable();
        }
    }

//        @FXML
//        public void initialize() {
//
//            codeColumn.setCellValueFactory(data ->
//                    new SimpleStringProperty(
//                            data.getValue().toString()
//
//
//                    )
//            );
//
//            typeColumn.setCellValueFactory(data ->
//                    new SimpleStringProperty(
//                            data.getValue().getType().toString()
//                    )
//            );
//
//            indoorColumn.setCellValueFactory(data ->
//                    new SimpleStringProperty(
//                            data.getValue().isIndoor() ? "Yes" : "No"
//                    )
//            );
//
//            facilityTable.setItems(facilities);
//
//        }
//
//
//        @FXML
//        private void onRemoveFacility() {
//            SportFacility selectedFacility =
//                    facilityTable.getSelectionModel().getSelectedItem();
//
//            if (selectedFacility == null) {
//                return;
//            }
//
//            service.removeFacility(selectedFacility);
//
//            facilities.remove(selectedFacility);
//
//            updateStatistics();        }
//
//        @FXML
//        private void loadSampleData() {
//
//            facilities.add(new SportFacility("T1", CourtType.TENNIS,true));
//
//            facilityTable.setItems(facilities);
//
//            totalFacilitiesLabel.setText(
//                    String.valueOf(facilities.size())
//            );
//
//            availableFacilitiesLabel.setText(
//                    String.valueOf(facilities.size())
//            );
//        }
//
//    @FXML
//    private void onAddFacility() {
//
//        SportFacility newFacility =
//                new SportFacility("F1", CourtType.FOOTBALL, true);
//
//        facilities.add(newFacility);
//    }
}

