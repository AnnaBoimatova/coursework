package com.insurance.client;

import javafx.scene.control.Alert;

public class MainController {
    public void showAbout() {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Об авторе");
        a.setHeaderText("Курсовая работа");
        a.setContentText("Попова Анна\nГруппа ДПИ23-1\n2025 год\nSpring Boot + PostgreSQL + JavaFX");
        a.show();
    }
}
