package hackathon.rjs_code;
import java.util.Scanner;
public class PatientAccount implements Messager {
		private String emailAdd;
		private String password;
		private String userName;
		
		public PatientAccount (String type, String emailAdd, String userName, String password) {
			this.emailAdd = emailAdd;
			this.password = password;
			this.userName = userName;
		}
		public String getEmailAdd() {
			return emailAdd;
		}
		public String getUserName() {
			return userName;
		}
		
//		public String patientMessage(DoctorAccount doctorAccount, String message) {
//			doctorAccount.getEmailAdd();
//		}

		public String readUserText() {
			Scanner s = new Scanner(System.in);
			System.out.print(getUserName()+" type your message: ");
			String userInput = s.nextLine();
			s.close();
		    return userInput;
		}
		
		public void sendMessage(DoctorAccount docAccount) {
			// TODO Auto-generated method stub
			String text = readUserText();
			try {
				System.out.println("Message Sent "+text);
				docAccount.recieveMessage(text);
				
			}
			catch(IllegalArgumentException e) {
				System.out.print(e);;
			}
		}
		public void recieveMessage(String message) {
			System.out.print(getUserName());
			System.out.println(" New Message: " + message);
		}
		

	}



