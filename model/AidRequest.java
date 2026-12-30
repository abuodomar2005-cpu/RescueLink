package model;

public class AidRequest {

    private String requestId;
    private int beneficiaryId;
    private String aidType;
    private int priority;
    private String status;

    public AidRequest(String requestId, int beneficiaryId, String aidType, int priority, String status) {
        this.requestId = requestId;
        this.beneficiaryId = beneficiaryId;
        this.aidType = aidType;
        this.priority = priority;
        this.status = status;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public int getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(int beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getAidType() {
        return aidType;
    }

    public void setAidType(String aidType) {
        this.aidType = aidType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getPriorityLabel() {
        switch (priority) {
            case 1:  return "Critical";
            case 2:  return "High";
            case 3:  return "Normal";
            default: return "Unknown";
        }
    }

    @Override
    public String toString() {
        return "Request[ID=" + requestId +
                ", Beneficiary=" + beneficiaryId +
                ", Type=" + aidType +
                ", Priority=" + getPriorityLabel() +
                ", Status=" + status + "]";
    }

}
