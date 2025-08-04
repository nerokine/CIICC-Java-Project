package FalconBank;

public class ComplaintRecord {
    public String complaint;
    public boolean isVerified;

    public ComplaintRecord(String complaint) {
        this.complaint = complaint;
        this.isVerified = false;
    }
}
