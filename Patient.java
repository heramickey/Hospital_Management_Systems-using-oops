
class Patient extends Person {

    private int patientId;
    private int age;
    private String address;

    
    Patient(int patientId, String name, int age,
            String contact, String address) {

        super(name, contact);

        this.patientId = patientId;
        this.age = age;
        this.address = address;
    }

    
    public int getPatientId() {
        return patientId;
    }

    
    @Override
    void displayDetails() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Contact: " + contact);
        System.out.println("Address: " + address);
    }
}

