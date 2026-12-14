import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents the person who owns a car insurance policy and stores the
 * contact, payment-card, and ZIP-code information shown in the UML diagram.
 *
 * Programmer: Kim
 * Date written: October 14, 2026
 */
public class KimPolicyOwner {

    /** Stores the unique identifier assigned to this policy owner. */
    private String policyOwnerID;

    /** Stores the policy owner's given name. */
    private String policyOwnerFirstName;

    /** Stores the policy owner's family name. */
    private String policyOwnerLastName;

    /** Stores the email address used to contact the policy owner. */
    private String policyOwnerEmail;

    /** Stores the payment card number for this policy owner. */
    private String policyOwnerCCNumber;

    /** Stores the expiration date of the policy owner's payment card. */
    private Date policyOwnerCCExpiration;

    /** Stores the five-digit ZIP code of the policy owner. */
    private String policyOwnerZIP;

    /**
     * Assigns an identifier to this policy owner.
     *
     * @param policyOwnerID the identifier entered for the policy owner
     */
    public void setPolicyOwnerID(String policyOwnerID) {
        this.policyOwnerID = policyOwnerID;
    }

    /**
     * Assigns the policy owner's first name.
     *
     * @param policyOwnerFirstName the owner's given name
     */
    public void setPolicyOwnerFirstName(String policyOwnerFirstName) {
        this.policyOwnerFirstName = policyOwnerFirstName;
    }

    /**
     * Assigns the policy owner's last name.
     *
     * @param policyOwnerLastName the owner's family name
     */
    public void setPolicyOwnerLastName(String policyOwnerLastName) {
        this.policyOwnerLastName = policyOwnerLastName;
    }

    /**
     * Assigns the policy owner's email address.
     *
     * @param policyOwnerEmail the owner's email address
     */
    public void setPolicyOwnerEmail(String policyOwnerEmail) {
        this.policyOwnerEmail = policyOwnerEmail;
    }

    /**
     * Assigns the policy owner's credit card number.
     *
     * @param policyOwnerCCNumber the payment-card number
     */
    public void setPolicyOwnerCCNumber(String policyOwnerCCNumber) {
        this.policyOwnerCCNumber = policyOwnerCCNumber;
    }

    /**
     * Assigns the expiration date of the policy owner's credit card.
     *
     * @param policyOwnerCCExpiration the card expiration date
     */
    public void setPolicyOwnerCCExpiration(Date policyOwnerCCExpiration) {
        this.policyOwnerCCExpiration = policyOwnerCCExpiration;
    }

    /**
     * Assigns the policy owner's ZIP code.
     *
     * @param policyOwnerZIP the five-digit ZIP code
     */
    public void setPolicyOwnerZIP(String policyOwnerZIP) {
        this.policyOwnerZIP = policyOwnerZIP;
    }

    /**
     * Returns the unique identifier for this policy owner.
     *
     * @return the policy owner ID
     */
    public String getPolicyOwnerID() {
        return policyOwnerID;
    }

    /**
     * Returns the policy owner's first name.
     *
     * @return the owner's given name
     */
    public String getPolicyOwnerFirstName() {
        return policyOwnerFirstName;
    }

    /**
     * Returns the policy owner's last name.
     *
     * @return the owner's family name
     */
    public String getPolicyOwnerLastName() {
        return policyOwnerLastName;
    }

    /**
     * Returns the policy owner's email address.
     *
     * @return the owner's email address
     */
    public String getPolicyOwnerEmail() {
        return policyOwnerEmail;
    }

    /**
     * Returns the policy owner's credit card number.
     *
     * @return the payment-card number
     */
    public String getPolicyOwnerCCNumber() {
        return policyOwnerCCNumber;
    }

    /**
     * Returns the expiration date of the policy owner's credit card.
     *
     * @return the card expiration date
     */
    public Date getPolicyOwnerCCExpiration() {
        return policyOwnerCCExpiration;
    }

    /**
     * Returns the policy owner's ZIP code.
     *
     * @return the ZIP code
     */
    public String getPolicyOwnerZIP() {
        return policyOwnerZIP;
    }

    /**
     * Creates the required display text for the policy owner's visible data.
     * The ID remains available through its accessor for matching this owner to
     * a policy, while the requested output format displays the five fields below.
     *
     * @return the formatted policy owner data
     */
    @Override
    public String toString() {
        // Formats the credit card expiration date as month/day/four-digit-year.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");

        return "Owner Name: " + policyOwnerFirstName + " " + policyOwnerLastName
                + System.lineSeparator()
                + "Policy owner Email: " + policyOwnerEmail
                + System.lineSeparator()
                + "Credit Card Number: " + policyOwnerCCNumber
                + System.lineSeparator()
                + "Expiration Date: " + dateFormatter.format(policyOwnerCCExpiration)
                + System.lineSeparator()
                + "ZIP: " + policyOwnerZIP;
    }
}
