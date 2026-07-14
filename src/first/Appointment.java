package first;

import java.time.LocalDate;

public class Appointment {

	private String patientName, doctorName, appointmentId;
	private String contact, age, gender;
	private LocalDate date;
	private String time, reason;

	public Appointment(String patientName, String doctorName, String appointmentId, String contact, String age,
			String gender, LocalDate date, String time, String reason) {
		this.patientName = patientName;
		this.doctorName = doctorName;
		this.appointmentId = appointmentId;
		this.contact = contact;
		this.age = age;
		this.gender = gender;
		this.date = date;
		this.time = time;
		this.reason = reason;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String v) {
		patientName = v;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String v) {
		doctorName = v;
	}

	public String getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(String v) {
		appointmentId = v;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String v) {
		contact = v;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String v) {
		age = v;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String v) {
		gender = v;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate v) {
		date = v;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String v) {
		time = v;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String v) {
		reason = v;
	}
}