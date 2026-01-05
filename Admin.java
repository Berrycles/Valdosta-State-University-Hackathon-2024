package hackathon.rjs_code;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public class Admin {
    private Map<String, PatientAccount> accounts = new HashMap<>();
    private Map<String, DoctorAccount> docAccounts = new HashMap<>();

    public Admin() {
        accounts = new HashMap<>();
        docAccounts = new HashMap<>();
    }

    public void createPatientAccount(String email, String username, String password) {
        PatientAccount patient = new PatientAccount("patient", email, username, password);
        accounts.put(username, patient);
        System.out.println("Patient Account created");
    }

    public void createDoctorAccount(String email, String username, String password, String employeeId) {
        DoctorAccount doctor = new DoctorAccount(email, username, password, employeeId);
        docAccounts.put(username, doctor);
        System.out.println("Doctor Account created");
    }

	

    public static void main(String[] args) {
        Admin admin = new Admin();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter account type (patient/doctor): ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("patient")) {
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            System.out.println("Enter username: ");
            String username = scanner.nextLine();
            System.out.println("Enter password: ");
            String password = scanner.nextLine();
            admin.createPatientAccount(email, username, password);
        } else if (type.equalsIgnoreCase("doctor")) {
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            System.out.println("Enter username: ");
            String username = scanner.nextLine();
            System.out.println("Enter password: ");
            String password = scanner.nextLine();
            System.out.println("Enter employeeId: ");
            String employeeId = scanner.nextLine();
            admin.createDoctorAccount(email, username, password, employeeId);
        } else {
            System.out.println("Invalid account type");
        }

        scanner.close();
    }
}
    

