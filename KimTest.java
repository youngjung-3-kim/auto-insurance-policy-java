import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

/**
 * Collects user input, creates one KimCarInsurancePolicy object and one
 * KimPolicyOwner object, and displays their data using their toString methods.
 *
 * Programmer: Kim
 * Date written: October 14, 2026
 */
public class KimTest {

    /** Stores the car insurance policy created by this test program. */
    private KimCarInsurancePolicy kimAutoPolicy;

    /** Stores the policy owner created by this test program. */
    private KimPolicyOwner kimPolicyOwner;

    /**
     * Runs the application by collecting the data for both UML objects and
     * printing the values returned by each object's toString method.
     *
     * @param args command-line arguments; this program does not use them
     */
    public static void main(String[] args) {
        // Reads the values typed by the user in the NetBeans output window.
        Scanner input = new Scanner(System.in);

        // Parses user-entered dates and enforces the required MM/dd/yyyy format.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");

        // Holds the KimTest instance so main can populate the two UML instance variables.
        KimTest testProgram = new KimTest();

        // Holds the policy owner ID shared by the policy and its owner object.
        String policyOwnerID;

        // Holds the text entered for the policy issue date before it is parsed.
        String issueDateText;

        // Holds the text entered for the policy expiration date before it is parsed.
        String expirationDateText;

        // Holds the text entered for the credit card expiration date before it is parsed.
        String cardExpirationText;

        // Holds the whole-dollar insured amount before it is converted to an int.
        String insuredAmountText;

        // Prevents invalid dates such as 02/30/2026 from being accepted.
        dateFormatter.setLenient(false);

        // Creates the car-insurance-policy object required by the assignment.
        testProgram.kimAutoPolicy = new KimCarInsurancePolicy();

        // Creates the policy-owner object required by the assignment.
        testProgram.kimPolicyOwner = new KimPolicyOwner();

        System.out.print("Type in the policy number and press enter: ");
        testProgram.kimAutoPolicy.setPolicyNumber(input.nextLine());

        System.out.print("Type in the policy owner ID and press enter: ");
        policyOwnerID = input.nextLine();
        testProgram.kimAutoPolicy.setPolicyOwnerID(policyOwnerID);
        testProgram.kimPolicyOwner.setPolicyOwnerID(policyOwnerID);

        System.out.print("Type in the issue date (MM/dd/yyyy) and press enter: ");
        issueDateText = input.nextLine();
        try {
            testProgram.kimAutoPolicy.setIssueDate(dateFormatter.parse(issueDateText));
        } catch (ParseException exception) {
            System.out.println("Invalid issue date. Please run the program again and use MM/dd/yyyy.");
            input.close();
            return;
        }

        System.out.print("Type in the policy expiration date (MM/dd/yyyy) and press enter: ");
        expirationDateText = input.nextLine();
        try {
            testProgram.kimAutoPolicy.setExpirationDate(dateFormatter.parse(expirationDateText));
        } catch (ParseException exception) {
            System.out.println("Invalid policy expiration date. Please run the program again and use MM/dd/yyyy.");
            input.close();
            return;
        }

        System.out.print("Type in the insured amount in whole dollars and press enter: ");
        insuredAmountText = input.nextLine();
        try {
            testProgram.kimAutoPolicy.setInsuredAmount(Integer.parseInt(insuredAmountText));
        } catch (NumberFormatException exception) {
            System.out.println("Invalid insured amount. Please run the program again and enter a whole number.");
            input.close();
            return;
        }

        System.out.print("Type in the car VIN and press enter: ");
        testProgram.kimAutoPolicy.setCarVIN(input.nextLine());

        System.out.print("Type in the policy owner's first name and press enter: ");
        testProgram.kimPolicyOwner.setPolicyOwnerFirstName(input.nextLine());

        System.out.print("Type in the policy owner's last name and press enter: ");
        testProgram.kimPolicyOwner.setPolicyOwnerLastName(input.nextLine());

        System.out.print("Type in the policy owner's email and press enter: ");
        testProgram.kimPolicyOwner.setPolicyOwnerEmail(input.nextLine());

        System.out.print("Type in the credit card number and press enter: ");
        testProgram.kimPolicyOwner.setPolicyOwnerCCNumber(input.nextLine());

        System.out.print("Type in the credit card expiration date (MM/dd/yyyy) and press enter: ");
        cardExpirationText = input.nextLine();
        try {
            testProgram.kimPolicyOwner.setPolicyOwnerCCExpiration(dateFormatter.parse(cardExpirationText));
        } catch (ParseException exception) {
            System.out.println("Invalid credit card expiration date. Please run the program again and use MM/dd/yyyy.");
            input.close();
            return;
        }

        System.out.print("Type in the ZIP code and press enter: ");
        testProgram.kimPolicyOwner.setPolicyOwnerZIP(input.nextLine());

        System.out.println();
        System.out.println(testProgram.kimAutoPolicy.toString());
        System.out.println(testProgram.kimPolicyOwner.toString());

        // Releases the input resource after all data has been read.
        input.close();
    }
}
