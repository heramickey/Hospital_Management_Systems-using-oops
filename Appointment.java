
import java.time.LocalDate;
import java.time.LocalTime;

class Appointment {

    int appointmentId;
    Patient patient;
    Doctor doctor;
    LocalDate date;
    LocalTime time;
    String status;

    
    Appointment(int appointmentId, Patient patient,
                Doctor doctor, LocalDate date, LocalTime time) {

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.status = "BOOKED";
    }

   
    void displayAppointment() {

        System.out.println("\n----- APPOINTMENT DETAILS -----");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient Name: " + patient.name);
        System.out.println("Doctor Name: " + doctor.name);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Status: " + status);
        System.out.println("-------------------------------");
    }
}

