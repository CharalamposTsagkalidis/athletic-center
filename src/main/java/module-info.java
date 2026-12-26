module com.example.athleticcenter.athleticcenter {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;


    opens com.example.athleticcenter.athleticcenter to javafx.fxml;
    exports com.example.athleticcenter.athleticcenter;
    exports com.example.athleticcenter.athleticcenter.domain;
    exports com.example.athleticcenter.athleticcenter.helper;
    exports com.example.athleticcenter.athleticcenter.service;
}