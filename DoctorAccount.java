package hackathon.rjs_code;
import java.util.Map;
//import java.io.File;
//import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class DoctorAccount extends Account implements Messager {
	private Map<Account, String> notes = new LinkedHashMap<>();
	private String employeeId;
	
	public String readUserText() {
		Scanner s = new Scanner(System.in);
		System.out.print(getUsername()+" type your message: ");
		String userInput = s.nextLine();
		s.close();
	    return userInput;
	    
	}
	public String getEmployeeId() {
		return employeeId;
	}

	public DoctorAccount(String emailadd, String userName, String passWord, String employeeId) {
		// TODO Auto-generated constructor stub
		super(emailadd, userName, passWord);
		this.employeeId= employeeId;
	}
	public void sendMessage(Account a) {
		// TODO Auto-generated method stub
		String text = readUserText();
		a.recieveMessage(text);
		System.out.println("Message Sent "+text);
		
	}
	public void recieveMessage(String message) {
		System.out.print(getUsername());
		System.out.println(" New Message: " + message);
	}
	public String createNote() {
//		File file = new File(name);
//		return file;
		String note = readUserText();
		return note;
		
	}
	public void addToNote(Account a) {
		notes.put(a,notes.get(a)+ readUserText());
	}
	public void replaceNote(Account a) {
		notes.put(a,notes.get(a));
	}
 }

	
	
	
	


