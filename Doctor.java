
class Doctor extends Person {

    private int doctorId;
    private String specialization;
    private double consultationFee;

   
    Doctor(int doctorId, String name, String specialization,
           double consultationFee, String contact) {

        super(name, contact);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

   
    public int getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    
    @Override
    void displayDetails() {

        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs." + consultationFee);
        System.out.println("Contact: " + contact);
    }
}

