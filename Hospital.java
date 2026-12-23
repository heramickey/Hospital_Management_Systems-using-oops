
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

class Hospital {

   
    ArrayList<Patient> patients = new ArrayList<>();
    ArrayList<Doctor> doctors = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();

    
    void addPatient(Patient p) {

        for (Patient existing : patients) {
            if (existing.getPatientId() == p.getPatientId()) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        patients.add(p);
        System.out.println("Patient registered successfully!");
    }

   
    void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient p : patients) {
            p.displayDetails();
            System.out.println("-------------------");
        }
    }

    Patient searchPatient(int id) {

        for (Patient p : patients) {
            if (p.getPatientId() == id) {
                return p;
            }
        }

        return null;
    }

  
    void addDoctor(Doctor d) {

        for (Doctor existing : doctors) {
            if (existing.getDoctorId() == d.getDoctorId()) {
                System.out.println("Doctor ID already exists!");
                return;
            }
        }

        doctors.add(d);
        System.out.println("Doctor added successfully!");
    }

  
    void displayDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        for (Doctor d : doctors) {
            d.displayDetails();
            System.out.println("-------------------");
        }
    }

    
    Doctor searchDoctor(int id) {

        for (Doctor d : doctors) {
            if (d.getDoctorId() == id) {
                return d;
            }
        }

        return null;
    }

    
    void bookAppointment(int appointmentId, Patient p,
                         Doctor d, LocalDate date, LocalTime time) {

        for (Appointment a : appointments) {

            if (a.appointmentId == appointmentId) {
                System.out.println("Appointment ID already exists!");
                return;
            }

            if (a.doctor.getDoctorId() == d.getDoctorId()
                    && a.date.equals(date)
                    && a.time.equals(time)
                    && a.status.equals("BOOKED")) {

                System.out.println("This time slot is already booked!");
                return;
            }
        }

        Appointment appointment =
                new Appointment(appointmentId, p, d, date, time);

        appointments.add(appointment);

        System.out.println("Appointment booked successfully!");
    }

   
    void displayAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment a : appointments) {
            a.displayAppointment();
        }
    }

    
    void cancelAppointment(int id) {

        for (Appointment a : appointments) {

            if (a.appointmentId == id) {

                if (a.status.equals("BOOKED")) {
                    a.status = "CANCELLED";
                    System.out.println("Appointment cancelled successfully!");
                } else {
                    System.out.println("This appointment cannot be cancelled.");
                }

                return;
            }
        }

        System.out.println("Appointment not found!");
    }
}
