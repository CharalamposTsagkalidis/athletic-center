package com.example.athleticcenter.athleticcenter;

import com.example.athleticcenter.athleticcenter.domain.SportCenter;
import com.example.athleticcenter.athleticcenter.domain.SportFacility;
import com.example.athleticcenter.athleticcenter.helper.CourtType;
import com.example.athleticcenter.athleticcenter.service.SportCenterService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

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

        @FXML
        private VBox addFacilityForm;

        @FXML
        private TextField facilityCodeField;

        @FXML
        private ComboBox<CourtType> facilityTypeCombo;

        @FXML
        private ComboBox<Boolean> indoorComboBox;

        public void setService(SportCenterService service){
            this.service = service;
            refreshTable();
        }

        public void setSportCenter(SportCenter sportCenter){
            this.sportCenter = sportCenter;
        }

    @FXML
    public void initialize() {

        codeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getCourtCode()
                )
        );

        typeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getType().toString()
                )
        );

        indoorColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().isIndoor() ? "Yes" : "No"
                )
        );

        facilityTable.setItems(facilities);

        facilityTypeCombo.getItems().setAll(CourtType.values());

        indoorComboBox.getItems().setAll(
                true,
                false
        );
        }

    private void refreshTable() {
        facilities.setAll(service.getFacilities());
        totalFacilitiesLabel.setText("Total Facilities: " + facilities.size());
        }

    @FXML
    private void onAddFacility() {

        addFacilityForm.setVisible(true);
        addFacilityForm.setManaged(true);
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

    @FXML
    private void onSaveFacility() {
            String code = facilityCodeField.getText();
            CourtType type = facilityTypeCombo.getValue();
            Boolean indoor = indoorComboBox.getValue();
        if (code == null || code.isBlank()
                || type == null
                || indoor == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill in all fields.");
            alert.showAndWait();
            return;
        }
        SportFacility facility =
                new SportFacility(code, type, indoor);

        service.addFacility(facility);

        refreshTable();

        onCancelAddFacility();
    }

    @FXML
    private void onCancelAddFacility() {
            addFacilityForm.setVisible(false);
            addFacilityForm.setManaged(false);
            facilityCodeField.clear();
            facilityTypeCombo.setValue(null);
            indoorComboBox.setValue(null);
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

