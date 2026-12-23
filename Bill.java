
class Bill {

    private double consultationFee;
    private double serviceCharge;
    private double totalAmount;
    private String paymentStatus;

    
    Bill(double consultationFee, double serviceCharge) {

        this.consultationFee = consultationFee;
        this.serviceCharge = serviceCharge;
        this.totalAmount = consultationFee + serviceCharge;
        this.paymentStatus = "PENDING";
    }

   
    void generateBill() {

        System.out.println("\n========== HOSPITAL BILL ==========");

        System.out.println("Consultation Fee: Rs." + consultationFee);

        System.out.println("Service Charge: Rs." + serviceCharge);

        System.out.println("-----------------------------------");

        System.out.println("Total Amount: Rs." + totalAmount);

        System.out.println("Payment Status: " + paymentStatus);

        System.out.println("===================================");
    }
}

