package GUI;

import Controller.SystemAPI;
import Models.*;
import DataStructures.MyLinkedList;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainGUI extends Application {

    private SystemAPI systemAPI = new SystemAPI();
    private BorderPane layout = new BorderPane();

    @Override
    public void start(Stage stage) {

        // -------- MENU BUTTONS --------
        Button btnAddPolitician = new Button("Add Politician");
        Button btnAddElection = new Button("Add Election");
        Button btnAddCandidate = new Button("Add Candidate");
        Button btnSearch = new Button("Search");
        Button btnShowTree = new Button("Show Tree");
        Button btnViewAll = new Button("View All");

        // NEW BUTTONS
        Button btnSave = new Button("Save");
        Button btnLoad = new Button("Load");

        HBox menuBar = new HBox(10,
                btnAddPolitician, btnAddElection, btnAddCandidate,
                btnSearch, btnShowTree, btnViewAll,
                btnSave, btnLoad
        );

        menuBar.setPadding(new Insets(10));
        layout.setTop(menuBar);

        // default center
        layout.setCenter(buildTreeView());

        // BUTTON ACTIONS
        btnAddPolitician.setOnAction(e -> layout.setCenter(buildAddPoliticianPane()));
        btnAddElection.setOnAction(e -> layout.setCenter(buildAddElectionPane()));
        btnAddCandidate.setOnAction(e -> layout.setCenter(buildAddCandidatePane()));
        btnSearch.setOnAction(e -> layout.setCenter(buildSearchPane()));
        btnShowTree.setOnAction(e -> layout.setCenter(buildTreeView()));
        btnViewAll.setOnAction(e -> layout.setCenter(buildViewAllPane()));

        // -------------------------
        // SAVE & LOAD BUTTON ACTIONS
        // -------------------------
        btnSave.setOnAction(e -> {
            systemAPI.saveToFile("data.txt");
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Data saved successfully!");
            alert.show();
        });

        btnLoad.setOnAction(e -> {
            systemAPI = new SystemAPI(); // reset everything
            systemAPI.loadFromFile("data.txt");
            layout.setCenter(buildTreeView()); // refresh UI
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Data loaded successfully!");
            alert.show();
        });

        Scene scene = new Scene(layout, 900, 600);
        stage.setScene(scene);
        stage.setTitle("Elections Information System");
        stage.show();
    }

    // --------------------------------------------------------------
    // ADD POLITICIAN
    // --------------------------------------------------------------
    private VBox buildAddPoliticianPane() {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        TextField nameField = new TextField();
        TextField dobField = new TextField();
        TextField partyField = new TextField();
        TextField countyField = new TextField();
        TextField imageField = new TextField();

        Button submit = new Button("Add Politician");
        Label status = new Label();

        submit.setOnAction(e -> {
            Politician p = new Politician(
                    nameField.getText(),
                    dobField.getText(),
                    partyField.getText(),
                    countyField.getText(),
                    imageField.getText()
            );

            systemAPI.addPolitician(p);
            status.setText("Politician added!");
        });

        pane.getChildren().addAll(
                new Label("Add Politician"),
                new Label("Name:"), nameField,
                new Label("DOB:"), dobField,
                new Label("Party:"), partyField,
                new Label("County:"), countyField,
                new Label("Image URL:"), imageField,
                submit, status
        );

        return pane;
    }

    // --------------------------------------------------------------
    // ADD ELECTION
    // --------------------------------------------------------------
    private VBox buildAddElectionPane() {

        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        ComboBox<ElectionType> typeBox = new ComboBox<>();
        typeBox.getItems().addAll(ElectionType.values());

        TextField locationField = new TextField();
        TextField yearField = new TextField();
        TextField seatsField = new TextField();

        Button submit = new Button("Add Election");
        Label status = new Label();

        submit.setOnAction(e -> {
            ElectionType type = typeBox.getValue();
            String loc = locationField.getText();
            int year = Integer.parseInt(yearField.getText());
            int seats = Integer.parseInt(seatsField.getText());

            Election election = new Election(type, loc, year, seats);
            systemAPI.addElection(election);

            status.setText("Election added!");
        });

        pane.getChildren().addAll(
                new Label("Add Election"),
                new Label("Type:"), typeBox,
                new Label("Location:"), locationField,
                new Label("Year:"), yearField,
                new Label("Seats:"), seatsField,
                submit, status
        );

        return pane;
    }

    // --------------------------------------------------------------
    // ADD CANDIDATE
    // --------------------------------------------------------------
    private VBox buildAddCandidatePane() {

        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        ComboBox<ElectionType> typeBox = new ComboBox<>();
        typeBox.getItems().addAll(ElectionType.values());

        TextField yearField = new TextField();
        TextField politicianNameField = new TextField();
        TextField partyField = new TextField();
        TextField votesField = new TextField();

        Button submit = new Button("Add Candidate");
        Label status = new Label();

        submit.setOnAction(e -> {
            ElectionType type = typeBox.getValue();
            int year = Integer.parseInt(yearField.getText());
            Politician p = systemAPI.getPoliticianAPI().findByName(politicianNameField.getText());
            int votes = Integer.parseInt(votesField.getText());

            if (p == null) {
                status.setText("Politician not found!");
                return;
            }

            Candidate c = new Candidate(p, partyField.getText(), votes);
            systemAPI.addCandidateToElection(type, year, c);

            status.setText("Candidate added.");
        });

        pane.getChildren().addAll(
                new Label("Add Candidate to Election"),
                new Label("Election Type:"), typeBox,
                new Label("Election Year:"), yearField,
                new Label("Politician Name:"), politicianNameField,
                new Label("Party at Election:"), partyField,
                new Label("Votes:"), votesField,
                submit, status
        );

        return pane;
    }

    // --------------------------------------------------------------
    // SEARCH POLITICIANS
    // --------------------------------------------------------------
    private VBox buildSearchPane() {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        TextField searchField = new TextField();
        searchField.setPromptText("Search politicians by name...");

        Button searchBtn = new Button("Search");
        TextArea results = new TextArea();

        searchBtn.setOnAction(e -> {
            MyLinkedList<Politician> found = systemAPI.searchPoliticiansByName(searchField.getText());
            results.setText("");

            for (Politician p : found) {
                results.appendText(p.toString() + "\n");
            }
        });

        pane.getChildren().addAll(
                new Label("Search Politicians"),
                searchField, searchBtn, results
        );

        return pane;
    }

    // --------------------------------------------------------------
    // VIEW ALL DATA
    // --------------------------------------------------------------
    private VBox buildViewAllPane() {
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(10));

        StringBuilder text = new StringBuilder();

        text.append("=== POLITICIANS ===\n");
        for (Politician p : systemAPI.listPoliticians()) {
            text.append(p.getName())
                    .append(" | ").append(p.getParty())
                    .append(" | ").append(p.getCounty())
                    .append(" | DOB: ").append(p.getDob())
                    .append("\n");
        }

        text.append("\n=== ELECTIONS ===\n");
        for (Election e : systemAPI.listElections()) {
            text.append(e.getYear()).append(" ").append(e.getType())
                    .append(" | ").append(e.getLocation())
                    .append(" | Seats: ").append(e.getSeats())
                    .append("\n");

            for (Candidate c : e.getCandidates()) {
                text.append("   -> ")
                        .append(c.getPolitician().getName())
                        .append(" | Votes: ").append(c.getVotes())
                        .append(" | Party: ").append(c.getPartyAtElection())
                        .append("\n");
            }
        }

        TextArea area = new TextArea(text.toString());
        area.setEditable(false);

        pane.getChildren().add(area);
        return pane;
    }

    // --------------------------------------------------------------
    // TREE VIEW
    // --------------------------------------------------------------
    private TreeView<String> buildTreeView() {

        TreeItem<String> root = new TreeItem<>("Elections System");
        root.setExpanded(true);

        TreeItem<String> polNode = new TreeItem<>("Politicians");
        for (Politician p : systemAPI.listPoliticians()) {
            polNode.getChildren().add(new TreeItem<>(p.getName()));
        }

        TreeItem<String> elNode = new TreeItem<>("Elections");
        for (Election e : systemAPI.listElections()) {
            TreeItem<String> eNode = new TreeItem<>(e.getYear() + " " + e.getType());

            TreeItem<String> candNode = new TreeItem<>("Candidates");
            for (Candidate c : e.getCandidates()) {
                candNode.getChildren().add(new TreeItem<>(c.getPolitician().getName() + " (" + c.getVotes() + ")"));
            }

            eNode.getChildren().add(candNode);
            elNode.getChildren().add(eNode);
        }

        root.getChildren().addAll(polNode, elNode);

        return new TreeView<>(root);
    }

    public static void main(String[] args) {
        launch();
    }
}
