package hackathon.rjs_code;

public class PatientAccountTest {

	public PatientAccountTest() {
		// TODO Auto-generated constructor stub
	}
	public static void main(String[]args) {
		Account pateint = new Account("rgberry@valdosta.edu","RJ", "jjjjoooo9999");
		Account pateint2 = new Account("jasonAckerman@valdosta.edu","Jason", "jjjjoooo9999");
		DoctorAccount docter = new DoctorAccount ("daveGibson@valdosta.edu","DrGib","jjjjoooo9999", "887999000");
		DoctorAccount docter2 = new DoctorAccount ("daveGibson@valdosta.com","DrGib2","jjjjoooo9999", "887999000");
		pateint.sendMessage(docter);
		pateint.sendMessage(docter);
//		pateint.sendMessage(pateint2,"hey Man he wont respond");
		docter.sendMessage(pateint);
		docter.sendMessage(docter2);
	}

}
