import javafx.application.Application;
import javafx.collections.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.animation.FadeTransition;
import javafx.util.Duration;
import javafx.scene.Node;

// Room class
class Room {
    int roomNo;
    String type;
    double price;
    boolean available = true;

    Room(int r, String t, double p) {
        roomNo = r;
        type = t;
        price = p;
    }
}

public class HotelManagementApp extends Application {

    ObservableList<Room> rooms = FXCollections.observableArrayList();

    TextField roomNoField = new TextField();
    TextField priceField = new TextField();
    ComboBox<String> typeBox = new ComboBox<>();

    Label message1 = new Label();
    Label message2 = new Label();
    Label message3 = new Label();

    // Animation
    private void applyFade(Node node) {
        FadeTransition ft = new FadeTransition(Duration.seconds(0.8), node);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

    // Hover
    private void addHoverEffect(Button btn) {
        btn.setStyle("-fx-background-color: #333; -fx-text-fill: white;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #555; -fx-text-fill: white;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #333; -fx-text-fill: white;"));
    }

    // TABLE SETUP (FIXED GRID)
    private void setupTable(TableView<Room> table) {

        TableColumn<Room, Integer> col1 = new TableColumn<>("Room No");
        TableColumn<Room, String> col2 = new TableColumn<>("Type");
        TableColumn<Room, Double> col3 = new TableColumn<>("Price");
        TableColumn<Room, String> col4 = new TableColumn<>("Status");

        col1.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().roomNo).asObject());

        col2.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().type));

        col3.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(data.getValue().price).asObject());

        col4.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().available ? "Vacant" : "Occupied"));

        // Column width
        col1.prefWidthProperty().bind(table.widthProperty().multiply(0.2));
        col2.prefWidthProperty().bind(table.widthProperty().multiply(0.3));
        col3.prefWidthProperty().bind(table.widthProperty().multiply(0.25));
        col4.prefWidthProperty().bind(table.widthProperty().multiply(0.25));

        // STATUS CELL (WITH BORDER FIX)
        col4.setCellFactory(column -> new TableCell<Room, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);

                    String color = item.equals("Vacant") ? "green" : "red";

                    setStyle(
                        "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-alignment: center;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 0.5;"
                    );
                }
            }
        });

        table.getColumns().addAll(col1, col2, col3, col4);
        table.setItems(rooms);

        // 🔥 TABLE STYLE (GRID + OUTER BORDER FIX)
        table.setStyle(
            "-fx-control-inner-background: black;" +
            "-fx-background-color: black;" +
            "-fx-table-cell-border-color: white;" +
            "-fx-border-color: white;" +
            "-fx-border-width: 1;" +
            "-fx-text-fill: white;"
        );

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
    }

    @Override
    public void start(Stage stage) {

        Label title = new Label("Welcome to Manipal Hotel");
        title.setStyle("-fx-font-size: 36px; -fx-text-fill: white; -fx-font-weight: bold;");

        Button addMenu = new Button("Add Room");
        Button bookMenu = new Button("Book Room");
        Button checkoutMenu = new Button("Checkout");

        addMenu.setPrefWidth(200);
        bookMenu.setPrefWidth(200);
        checkoutMenu.setPrefWidth(200);

        addHoverEffect(addMenu);
        addHoverEffect(bookMenu);
        addHoverEffect(checkoutMenu);

        VBox menuLayout = new VBox(30, title, addMenu, bookMenu, checkoutMenu);
        menuLayout.setStyle("-fx-alignment: center; -fx-background-color: black; -fx-padding: 50;");
        Scene menuScene = new Scene(menuLayout, 900, 600);

        TableView<Room> table1 = new TableView<>();
        TableView<Room> table2 = new TableView<>();
        TableView<Room> table3 = new TableView<>();

        setupTable(table1);
        setupTable(table2);
        setupTable(table3);

        typeBox.getItems().addAll("Standard", "Deluxe", "Superior", "Junior Suite", "Suite");

        GridPane addForm = new GridPane();
        addForm.setHgap(15);
        addForm.setVgap(15);

        addForm.add(new Label("Room No:"), 0, 0);
        addForm.add(roomNoField, 1, 0);

        addForm.add(new Label("Type:"), 0, 1);
        addForm.add(typeBox, 1, 1);

        addForm.add(new Label("Price:"), 0, 2);
        addForm.add(priceField, 1, 2);

        Button addBtn = new Button("Add Room");
        Button back1 = new Button("Back");

        addHoverEffect(addBtn);

        message1.setStyle("-fx-text-fill: white;");

        VBox addLayout = new VBox(20, addForm, new VBox(table1), addBtn, back1, message1);
        addLayout.setStyle("-fx-background-color: black; -fx-padding: 20;");
        Scene addScene = new Scene(addLayout, 900, 600);

        Button bookBtn = new Button("Book Room");
        Button back2 = new Button("Back");

        addHoverEffect(bookBtn);

        message2.setStyle("-fx-text-fill: white;");

        VBox bookLayout = new VBox(20, new VBox(table2), bookBtn, back2, message2);
        bookLayout.setStyle("-fx-background-color: black; -fx-padding: 20;");
        Scene bookScene = new Scene(bookLayout, 900, 600);

        Button checkoutBtn2 = new Button("Checkout");
        Button back3 = new Button("Back");

        addHoverEffect(checkoutBtn2);

        message3.setStyle("-fx-text-fill: white;");

        VBox checkoutLayout = new VBox(20, new VBox(table3), checkoutBtn2, back3, message3);
        checkoutLayout.setStyle("-fx-background-color: black; -fx-padding: 20;");
        Scene checkoutScene = new Scene(checkoutLayout, 900, 600);

        // Add
        addBtn.setOnAction(e -> {
            try {
                int no = Integer.parseInt(roomNoField.getText());
                String type = typeBox.getValue();
                double price = Double.parseDouble(priceField.getText());

                for (Room r : rooms) {
                    if (r.roomNo == no) {
                        message1.setText("Room already exists!");
                        return;
                    }
                }

                rooms.add(new Room(no, type, price));
                message1.setText("Room Added Successfully");

                roomNoField.clear();
                priceField.clear();

            } catch (Exception ex) {
                message1.setText("Invalid Input!");
            }
        });

        // Book
        bookBtn.setOnAction(e -> {
            Room r = table2.getSelectionModel().getSelectedItem();

            if (r == null) {
                message2.setText("Select a room!");
                return;
            }

            if (r.available) {
                r.available = false;
                table1.refresh(); table2.refresh(); table3.refresh();
                message2.setText("Room Booked Successfully");
            } else {
                message2.setText("Room Already Booked");
            }
        });

        // Checkout
        checkoutBtn2.setOnAction(e -> {
            Room r = table3.getSelectionModel().getSelectedItem();

            if (r == null) {
                message3.setText("Select a room!");
                return;
            }

            if (!r.available) {
                r.available = true;
                table1.refresh(); table2.refresh(); table3.refresh();
                message3.setText("Room Checked Out Successfully");
            } else {
                message3.setText("Room is Vacant, cannot Checkout");
            }
        });

        addMenu.setOnAction(e -> { stage.setScene(addScene); applyFade(addLayout); });
        bookMenu.setOnAction(e -> { stage.setScene(bookScene); applyFade(bookLayout); });
        checkoutMenu.setOnAction(e -> { stage.setScene(checkoutScene); applyFade(checkoutLayout); });

        back1.setOnAction(e -> stage.setScene(menuScene));
        back2.setOnAction(e -> stage.setScene(menuScene));
        back3.setOnAction(e -> stage.setScene(menuScene));

        stage.setTitle("Hotel Management System");
        stage.setScene(menuScene);
        stage.show();

        applyFade(menuLayout);
    }

    public static void main(String[] args) {
        launch(args);
    }
}