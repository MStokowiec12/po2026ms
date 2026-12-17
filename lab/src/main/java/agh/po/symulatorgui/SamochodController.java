package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.image.Image;

public class SamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField statusTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    @FXML private Label carLabel;


    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;
    private Image car1Image;
    private Image car2Image;

    @FXML
    public void initialize() {
        Sprzeglo sprzeglo1 = new Sprzeglo("Sachs", "Standard");
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("Aisin", "Manual 6", 6, sprzeglo1);
        Silnik silnik1 = new Silnik("Mazda", "MX-5", 7500);
        samochody.add(new Samochod(silnik1, skrzynia1, sprzeglo1, new Pozycja(0, 0)));

        Sprzeglo sprzeglo2 = new Sprzeglo("Valeo", "Sport");
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Getrag", "Manual 5", 5, sprzeglo2);
        Silnik silnik2 = new Silnik("Honda", "S2000", 9000);
        samochody.add(new Samochod(silnik2, skrzynia2, sprzeglo2, new Pozycja(80, 40)));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });
        car1Image = new Image(getClass().getResource("/images/car.png").toExternalForm());
        car2Image = new Image(getClass().getResource("/images/car2.png").toExternalForm());
        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            clearFields();
            return;
        }
        carImageView.setVisible(true);

        modelTextField.setText(samochod.toString());
        registrationTextField.setText("—");
        weightTextField.setText("—");
        speedTextField.setText(samochod.getPredkosc() + " km/h");
        statusTextField.setText(samochod.isWlaczony() ? "Włączony" : "Wyłączony");

        SkrzyniaBiegow skrzynia = samochod.getSkrzyniaBiegow();
        fillKomponent(skrzynia, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText(skrzynia.getAktualnyBieg() + " / " + skrzynia.getIloscBiegow());

        Silnik silnik = samochod.getSilnik();
        fillKomponent(silnik, engineNameTextField, enginePriceTextField, engineWeightTextField);
        rpmTextField.setText(silnik.getObroty() + " / " + silnik.getMaxObroty());

        Sprzeglo sprzeglo = samochod.getSprzeglo();
        fillKomponent(sprzeglo, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
        clutchStateTextField.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        double x = samochod.getAktualnaPozycja().getX();
        double y = samochod.getAktualnaPozycja().getY();
        carImageView.setTranslateX(x);
        carImageView.setTranslateY(y);
        carLabel.setTranslateX(x);
        carLabel.setTranslateY(y);
        carLabel.setText(samochod.toString());

        if (samochod == samochody.get(0)) {
            carImageView.setImage(car1Image);
        } else {
            carImageView.setImage(car2Image);
        }
    }

    private void fillKomponent(Komponent k, TextField nameField, TextField priceField, TextField weightField) {
        nameField.setText(k.getProducent() + " " + k.getModel());
        priceField.setText("—");
        weightField.setText("—");
    }

    private void clearFields() {
        TextField[] all = {
                modelTextField, registrationTextField, weightTextField, speedTextField, statusTextField,
                gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField
        };
        for (TextField tf : all) {
            tf.clear();
        }
        carLabel.setText("");
        carImageView.setVisible(false);
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzyniaBiegow().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzyniaBiegow().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGasUpButton() {
        if (samochod == null) return;
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onGasDownButton() {
        if (samochod == null) return;
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.getSprzeglo().zwolnij();
        refresh();
    }

    @FXML
    private void onRemoveCarButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }
}