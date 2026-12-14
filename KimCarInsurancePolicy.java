import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents the car-insurance-policy information for one insured vehicle.
 * This class stores the policy number, policy owner ID, dates, insured amount,
 * and vehicle identification number, and it supplies the access methods shown
 * in the UML diagram.
 *
 * Programmer: Kim
 * Date written: October 14, 2026
 */
public class KimCarInsurancePolicy {

    /** Stores the unique number assigned to this car insurance policy. */
    private String policyNumber;

    /** Stores the ID of the policy owner associated with this policy. */
    private String policyOwnerID;

    /** Stores the calendar date on which this policy was issued. */
    private Date issueDate;

    /** Stores the calendar date on which this policy expires. */
    private Date expirationDate;

    /** Stores the dollar amount paid when the insured vehicle is lost. */
    private int insuredAmount;

    /** Stores the vehicle identification number for the insured car. */
    private String carVIN;

    /**
     * Assigns a policy number to this car insurance policy.
     *
     * @param policyNumber the policy number entered for this policy
     */
    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    /**
     * Assigns the ID of the owner who holds this policy.
     *
     * @param policyOwnerID the policy owner's identifier
     */
    public void setPolicyOwnerID(String policyOwnerID) {
        this.policyOwnerID = policyOwnerID;
    }

    /**
     * Assigns the date on which this policy begins.
     *
     * @param issueDate the policy issue date
     */
    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    /**
     * Assigns the date on which this policy ends.
     *
     * @param expirationDate the policy expiration date
     */
    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }

    /**
     * Assigns the amount of money insured by this policy.
     *
     * @param insuredAmount the insured amount in whole dollars
     */
    public void setInsuredAmount(int insuredAmount) {
        this.insuredAmount = insuredAmount;
    }

    /**
     * Assigns the VIN of the vehicle covered by this policy.
     *
     * @param carVIN the vehicle identification number
     */
    public void setCarVIN(String carVIN) {
        this.carVIN = carVIN;
    }

    /**
     * Returns the policy number stored for this policy.
     *
     * @return the policy number
     */
    public String getPolicyNumber() {
        return policyNumber;
    }

    /**
     * Returns the ID of the owner associated with this policy.
     *
     * @return the policy owner ID
     */
    public String getPolicyOwnerID() {
        return policyOwnerID;
    }

    /**
     * Returns the date on which this policy was issued.
     *
     * @return the issue date
     */
    public Date getIssueDate() {
        return issueDate;
    }

    /**
     * Returns the date on which this policy expires.
     *
     * @return the expiration date
     */
    public Date getExpirationDate() {
        return expirationDate;
    }

    /**
     * Returns the amount insured by this policy.
     *
     * @return the insured amount in whole dollars
     */
    public int getInsuredAmount() {
        return insuredAmount;
    }

    /**
     * Returns the vehicle identification number for the covered car.
     *
     * @return the car VIN
     */
    public String getCarVIN() {
        return carVIN;
    }

    /**
     * Creates the required display text for the car-insurance-policy data.
     * The policy owner ID is retained for linking the two objects, while the
     * requested output format displays the policy's five visible data values.
     *
     * @return the formatted policy data
     */
    @Override
    public String toString() {
        // Formats Date objects in the month/day/four-digit-year format required by the assignment.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");

        return "Policy Number: " + policyNumber
                + System.lineSeparator()
                + "Issue Date: " + dateFormatter.format(issueDate)
                + System.lineSeparator()
                + "Expiration Date: " + dateFormatter.format(expirationDate)
                + System.lineSeparator()
                + "Insured Amount: $" + insuredAmount
                + System.lineSeparator()
                + "VIN: " + carVIN;
    }
}
