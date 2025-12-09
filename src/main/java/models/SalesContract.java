package models;

public class SalesContract {

    private int contractId;
    private String contractDate;
    private String customerName;
    private String customerEmail;
    private String vehicleVin;
    private double totalPrice;
    private double monthlyPayment;
    private double salesTax;
    private double recordingFee;
    private double processingFee;
    private boolean isFinanced;

    // Constructor for creating a new sales contract
    public SalesContract(String contractDate, String customerName, String customerEmail,
                         String vehicleVin, double totalPrice, double monthlyPayment,
                         double salesTax, double recordingFee, double processingFee,
                         boolean isFinanced) {
        this.contractDate = contractDate;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vehicleVin = vehicleVin;
        this.totalPrice = totalPrice;
        this.monthlyPayment = monthlyPayment;
        this.salesTax = salesTax;
        this.recordingFee = recordingFee;
        this.processingFee = processingFee;
        this.isFinanced = isFinanced;
    }

    // Getters and setters for all properties
    public int getContractId() { return contractId; }
    public void setContractId(int contractId) { this.contractId = contractId; }

    public String getContractDate() { return contractDate; }
    public void setContractDate(String contractDate) { this.contractDate = contractDate; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(String vehicleVin) { this.vehicleVin = vehicleVin; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(double monthlyPayment) { this.monthlyPayment = monthlyPayment; }

    public double getSalesTax() { return salesTax; }
    public void setSalesTax(double salesTax) { this.salesTax = salesTax; }

    public double getRecordingFee() { return recordingFee; }
    public void setRecordingFee(double recordingFee) { this.recordingFee = recordingFee; }

    public double getProcessingFee() { return processingFee; }
    public void setProcessingFee(double processingFee) { this.processingFee = processingFee; }

    public boolean isFinanced() { return isFinanced; }
    public void setFinanced(boolean financed) { isFinanced = financed; }
}
