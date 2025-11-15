module uniquindio.edu.co.db_project_store {
    requires javafx.controls;
    requires javafx.fxml;


    opens uniquindio.edu.co.db_project_store to javafx.fxml;
    exports uniquindio.edu.co.db_project_store;
}