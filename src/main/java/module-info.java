module com.example.practicewithsalomey {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.practicewithsalomey to javafx.fxml;
    exports com.example.practicewithsalomey;
}