
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

class Main {

    static Scanner sc = new Scanner(System.in);
    static Hospital hospital = new Hospital();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    patientMenu();
                    break;

                case 2:
                    doctorMenu();
                    break;

                case 3:
                    appointmentMenu();
                    break;

                case 4:
                    billingMenu();
                    break;

                case 5:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

   
    static void patientMenu() {

        System.out.println("\n1. Register Patient");
        System.out.println("2. Display Patients");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Contact: ");
            String contact = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            if (id <= 0 || age <= 0 ||
                    name.isBlank() || contact.isBlank()
                    || address.isBlank()) {

                System.out.println("Invalid patient details!");
                return;
            }

            Patient p = new Patient(id, name, age, contact, address);
            hospital.addPatient(p);
        }

        else if (choice == 2) {
            hospital.displayPatients();
        }

        else {
            System.out.println("Invalid choice!");
        }
    }

    
    static void doctorMenu() {

        System.out.println("\n1. Add Doctor");
        System.out.println("2. Display Doctors");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Enter Doctor ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter Consultation Fee: ");
            double fee = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Contact: ");
            String contact = sc.nextLine();

            if (id <= 0 || fee < 0 || !Double.isFinite(fee)
                    || name.isBlank() || specialization.isBlank()
                    || contact.isBlank()) {

                System.out.println("Invalid doctor details!");
                return;
            }

            Doctor d = new Doctor(id, name, specialization, fee, contact);
            hospital.addDoctor(d);
        }

        else if (choice == 2) {
            hospital.displayDoctors();
        }

        else {
            System.out.println("Invalid choice!");
        }
    }

    
    static void appointmentMenu() {

        System.out.println("\n1. Book Appointment");
        System.out.println("2. Display Appointments");
        System.out.println("3. Cancel Appointment");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Enter Appointment ID: ");
            int appointmentId = sc.nextInt();

            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();
            sc.nextLine();

            Patient p = hospital.searchPatient(patientId);
            Doctor d = hospital.searchDoctor(doctorId);

            if (p == null || d == null) {
                System.out.println("Patient or Doctor not found!");
                return;
            }

            System.out.print("Enter Date (YYYY-MM-DD): ");
            String dateInput = sc.nextLine();

            System.out.print("Enter Time (HH:MM): ");
            String timeInput = sc.nextLine();

            try {

                LocalDate date = LocalDate.parse(dateInput);
                LocalTime time = LocalTime.parse(timeInput);

                hospital.bookAppointment(
                    appointmentId, p, d, date, time
                );

            } catch (Exception e) {
                System.out.println("Invalid date or time format!");
            }
        }

        else if (choice == 2) {
            hospital.displayAppointments();
        }

        else if (choice == 3) {

            System.out.print("Enter Appointment ID: ");
            int id = sc.nextInt();

            hospital.cancelAppointment(id);
        }

        else {
            System.out.println("Invalid choice!");
        }
    }

   
    static void billingMenu() {

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();

        Doctor d = hospital.searchDoctor(doctorId);

        if (d == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter Service Charge: ");
        double charge = sc.nextDouble();

        if (charge < 0 || !Double.isFinite(charge)) {
            System.out.println("Invalid service charge!");
            return;
        }

        Bill bill = new Bill(d.getConsultationFee(), charge);

        bill.generateBill();
    }
}
