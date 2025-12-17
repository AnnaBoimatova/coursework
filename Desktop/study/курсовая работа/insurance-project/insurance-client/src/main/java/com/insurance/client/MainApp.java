package com.insurance.client;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane();
        tabs.getTabs().addAll(
            new Tab("Продукты", new Label("ОСАГО — 12 990 ₽\nДМС — 45 900 ₽\nКАСКО — 52 000 ₽")),
            new Tab("Акции", new Label("• Скидка 20% на ДМС\n• Семейный пакет ОСАГО")),
            new Tab("FAQ", new Label("• Как оформить? — Онлайн или в офисе\n• Что при ДТП? — Звонить 112 и нам")),
            new Tab("Статистика", new Label("Москва — 12 офисов, 45 агентов\nСПб — 8 офисов, 30 агентов")),
            new Tab("Админка", new Label("CRUD через Swagger:\nhttp://localhost:8080/swagger-ui.html"))
        );
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        MenuBar menuBar = new MenuBar();
        Menu menu = new Menu("Справка");
        MenuItem about = new MenuItem("Об авторе");
        about.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle("Об авторе");
            a.setHeaderText("Курсовая работа");
            a.setContentText("Попова Анна\nГруппа ДПИ23-1\n2025 год\nSpring Boot + PostgreSQL + JavaFX");
            a.show();
        });
        menu.getItems().add(about);
        menuBar.getMenus().add(menu);

        VBox root = new VBox(menuBar, new Label("Информационно-справочная система страховой компании", 
            new Style("-fx-font-size: 20; -fx-font-weight: bold; -fx-padding: 20"))), tabs);
        root.setStyle("-fx-padding: 20");

        stage.setScene(new Scene(root, 1000, 700));
        stage.setTitle("Страховая компания — Попова Анна, ДПИ23-1");
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}
