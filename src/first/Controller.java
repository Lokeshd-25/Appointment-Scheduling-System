package first;

import java.time.LocalDate;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Controller {

	@FXML
	private TextField patientField, doctorField, idField, reasonField;

	@FXML
	private TextField contactField, ageField;

	@FXML
	private ComboBox<String> genderBox;

	@FXML
	private DatePicker dateField;

	@FXML
	private ComboBox<String> hourBox, minuteBox, ampmBox;

	@FXML
	private TableView<Appointment> table;

	@FXML
	private TableColumn<Appointment, String> patientCol, doctorCol, idCol, contactCol, ageCol, genderCol, dateCol,
			timeCol, reasonCol;

	private ObservableList<Appointment> data = FXCollections.observableArrayList();

	@FXML
	public void initialize() {

		patientCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatientName()));
		doctorCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDoctorName()));
		idCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAppointmentId()));
		contactCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getContact()));
		ageCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAge()));
		genderCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGender()));
		dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDate().toString()));
		timeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTime()));
		reasonCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getReason()));

		table.setItems(data);

		for (int i = 1; i <= 12; i++) {
			hourBox.getItems().add(String.format("%02d", i));
		}

		for (int i = 0; i < 60; i++) {
			minuteBox.getItems().add(String.format("%02d", i));
		}

		ampmBox.getItems().addAll("AM", "PM");

		hourBox.setPromptText("HH");
		minuteBox.setPromptText("MM");
		ampmBox.setPromptText("AM/PM");

		genderBox.getItems().addAll("Male", "Female", "Other");

		dateField.setDayCellFactory(picker -> new DateCell() {
			@Override
			public void updateItem(LocalDate date, boolean empty) {
				super.updateItem(date, empty);

				if (date.isBefore(LocalDate.now())) {
					setDisable(true);
					setStyle("-fx-background-color: #ffc0cb;");
				}
			}
		});

		table.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
			if (selected != null) {
				patientField.setText(selected.getPatientName());
				doctorField.setText(selected.getDoctorName());
				idField.setText(selected.getAppointmentId());
				contactField.setText(selected.getContact());
				ageField.setText(selected.getAge());
				genderBox.setValue(selected.getGender());
				dateField.setValue(selected.getDate());
				reasonField.setText(selected.getReason());
			}
		});
	}

	@FXML
	public void addData() {

		if (patientField.getText().isEmpty() || doctorField.getText().isEmpty() || idField.getText().isEmpty()
				|| dateField.getValue() == null || reasonField.getText().isEmpty() || contactField.getText().isEmpty()
				|| ageField.getText().isEmpty() || genderBox.getValue() == null || hourBox.getValue() == null
				|| minuteBox.getValue() == null || ampmBox.getValue() == null) {

			new Alert(Alert.AlertType.WARNING, "Please fill all fields").showAndWait();
			return;
		}

		if (dateField.getValue().isBefore(LocalDate.now())) {
			new Alert(Alert.AlertType.ERROR, "Cannot select past date").showAndWait();
			return;
		}

		String time = hourBox.getValue() + ":" + minuteBox.getValue() + " " + ampmBox.getValue();

		Appointment a = new Appointment(patientField.getText(), doctorField.getText(), idField.getText(),
				contactField.getText(), ageField.getText(), genderBox.getValue(), dateField.getValue(), time,
				reasonField.getText());

		data.add(a);
		clear();
	}

	@FXML
	public void updateData() {
		Appointment a = table.getSelectionModel().getSelectedItem();

		if (a != null) {

			if (dateField.getValue().isBefore(LocalDate.now())) {
				new Alert(Alert.AlertType.ERROR, "Cannot select past date").showAndWait();
				return;
			}

			a.setPatientName(patientField.getText());
			a.setDoctorName(doctorField.getText());
			a.setAppointmentId(idField.getText());
			a.setContact(contactField.getText());
			a.setAge(ageField.getText());
			a.setGender(genderBox.getValue());
			a.setDate(dateField.getValue());
			a.setTime(hourBox.getValue() + ":" + minuteBox.getValue() + " " + ampmBox.getValue());
			a.setReason(reasonField.getText());

			table.refresh();
		}
	}

	@FXML
	public void deleteData() {
		Appointment a = table.getSelectionModel().getSelectedItem();
		if (a != null) {
			data.remove(a);
		}
	}

	@FXML
	public void searchData() {
		String search = patientField.getText().toLowerCase();

		ObservableList<Appointment> filtered = FXCollections.observableArrayList();

		for (Appointment a : data) {
			if (a.getPatientName().toLowerCase().contains(search)) {
				filtered.add(a);
			}
		}

		if (filtered.isEmpty()) {
			new Alert(Alert.AlertType.INFORMATION, "No record found").showAndWait();
		} else {
			table.setItems(filtered);
		}
	}

	@FXML
	public void viewData() {
		table.setItems(data);
	}

	private void clear() {
		patientField.clear();
		doctorField.clear();
		idField.clear();
		contactField.clear();
		ageField.clear();
		genderBox.setValue(null);
		dateField.setValue(null);
		reasonField.clear();
	}
}